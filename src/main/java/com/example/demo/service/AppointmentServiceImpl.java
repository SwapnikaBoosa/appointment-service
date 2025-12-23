package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.AppointmentRepository;

import com.example.demo.dto.AppointmentRequestDto;
import com.example.demo.dto.AppointmentResponseDto;
import com.example.demo.dto.PatientDetailsResponseDto;
import com.example.demo.dto.StaffDetailsResponseDto;

import com.example.demo.enumType.ScheduleStatus;
import com.example.demo.enumType.SlotType;
import com.example.demo.exception.DoctorHasAnotherAppointmentException;
import com.example.demo.exception.DoctorInActiveException;
import com.example.demo.exception.DoctorNotAvailableOnDateAndSlotException;

import com.example.demo.exception.DownstreamServiceException;
import com.example.demo.exception.NotADoctorException;
import com.example.demo.exception.PatientHasAnotherAppointmentException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.feign.PatientFeignClient;
import com.example.demo.feign.StaffFeignClient;
import com.example.demo.mapper.AppointmentMapper;
import com.example.demo.model.AppointmentDetails;
import com.example.demo.utility.AppointmentIdGenerator;

import feign.FeignException;

@Service
public class AppointmentServiceImpl implements AppointmentService {
	@Autowired
	private StaffFeignClient staffFeignClient;

	@Autowired
	private PatientFeignClient patientFeignClient;

	@Autowired
	AppointmentIdGenerator appointmentIdgenerator;

	@Autowired
	private AppointmentRepository appointmentRepository;

	public AppointmentResponseDto bookAppointment(AppointmentRequestDto appointmentRequestDto) {

		String staffId = appointmentRequestDto.getStaffId();
		
		String patientId = appointmentRequestDto.getPatientId();
		
		SlotType slotType = appointmentRequestDto.getSlotType();
		
		LocalDate dateOfAppointment = appointmentRequestDto.getDateOfAppointment();
		
		
		StaffDetailsResponseDto staffDetails;
		
		PatientDetailsResponseDto patientDetails;

		// checking patient id is present or not

		try {
			patientDetails = patientFeignClient.getPatientDetailsById(patientId);
		} catch (FeignException.NotFound e) {
			throw new ResourceNotFoundException("no such patient available with patient id:" + patientId);
		} catch (FeignException e) {
			throw new DownstreamServiceException("Patient service is unavailable. Try again later.");
		}
       
		//checking doctor id is present or not
		
		try {
			staffDetails = staffFeignClient.getStaffDetails(staffId);
		} catch (FeignException.NotFound e) {
			throw new ResourceNotFoundException("no such doctor available with staff id:" + staffId);
		} catch (FeignException e) {
			throw new DownstreamServiceException("Staff service is unavailable. Try again later.");
		}

		
		// check whether that present staffId is doctor or not

		if (!staffDetails.getRole().equalsIgnoreCase("DOCTOR")) {
			throw new NotADoctorException("Staff id " + staffId + " is not a doctor");
		}

		// CHECK whether that doctor is active or not

		if (!staffDetails.isActive()) {
			throw new DoctorInActiveException("Doctor " + staffId + " is not active");
		}
		
				
		// that doctor is available on that date and time? 

		String date = appointmentRequestDto
                .getDateOfAppointment()
                .toString();
		
		Boolean doctorAvailability;
		try {
			doctorAvailability = staffFeignClient.isDoctorAvailable(staffId,
			        date, appointmentRequestDto.getSlotType());
			System.out.println("doctor availability: "+doctorAvailability);
			//doctor availability: <200 OK OK,true,[cache-control:"no-cache, no-store, max-age=0, must-revalidate", connection:"keep-alive", content-type:"application/json", date:"Fri, 19 Dec 2025 05:28:47 GMT", expires:"0", keep-alive:"timeout=60", pragma:"no-cache", transfer-encoding:"chunked", x-content-type-options:"nosniff", x-frame-options:"DENY", x-xss-protection:"0"]>
		} catch (FeignException.NotFound e) {
			throw new ResourceNotFoundException("Doctor not found with id " + staffId);
		}

		catch (FeignException e) {
			throw new DownstreamServiceException("Staff service is unavailable. Try again later.");
		}

		

		// if doctorAvailability didnt get neither true nor false
		if (doctorAvailability == null) {
			throw new DownstreamServiceException(
			        "Staff service returned invalid availability response for doctorId=" + staffId);
		}

		if (!doctorAvailability) {
			throw new DoctorNotAvailableOnDateAndSlotException("Doctor " + staffId + " not available on "
			        + appointmentRequestDto.getDateOfAppointment() + " at " + appointmentRequestDto.getSlotType());
		}

	
		//check appointment table whether this doctor(available true) is booked for any other appointment in same slot and date
		
        boolean existsByStaffIdAndDateOfAppointmentAndSloteType = appointmentRepository.existsByStaffIdAndDateOfAppointmentAndSloteType(staffId, dateOfAppointment, slotType);
        
        if(existsByStaffIdAndDateOfAppointmentAndSloteType)
        {
        	throw new DoctorHasAnotherAppointmentException
        	("Doctor ("+ staffId +" )  has another appointment   on  "+dateOfAppointment+ " at "+slotType);
        }
        
        
      //check appointment table whether this patient is booked for any other appointment in same slot and date with other doctor?
        
        boolean existsByPatientIdAndDateOfAppointmentAndSlotType = appointmentRepository.existsByPatientIdAndDateOfAppointmentAndSloteType(patientId, dateOfAppointment, slotType);
        
       if(existsByPatientIdAndDateOfAppointmentAndSlotType)
       {
    	   throw new PatientHasAnotherAppointmentException
    	   ("Patient ( "+patientId+" )"+ " has another appointment with other doctor on this "+dateOfAppointment+ " at "+slotType);
    	   
       }
        
  
		AppointmentDetails entity = AppointmentMapper.toEntity(appointmentRequestDto);

		String appointId = appointmentIdgenerator.generateAppointmentId();

		entity.setAppointmentId(appointId);
		entity.setActive(true);
		entity.setScheduleStatus(ScheduleStatus.SCHEDULED);
		appointmentRepository.save(entity);

		AppointmentResponseDto dto = AppointmentMapper.toDto(entity);

		dto.setPatientName(patientDetails.getPatientName());
		dto.setStaffName(staffDetails.getFirstName());

		return dto;

	}
	
	@Override
	public AppointmentResponseDto getAppointmentById(String appointmentId)
	{
		AppointmentDetails appointmentDetails = appointmentRepository.findByAppointmentId(appointmentId)
				.orElseThrow(()-> new ResourceNotFoundException("No appointment found with appointmentId: " + appointmentId));
		
		AppointmentResponseDto dto = AppointmentMapper.toDto(appointmentDetails);
		return dto;
		
	}
	
	
	@Override
	public List<AppointmentResponseDto> getAll()
	{
		List<AppointmentResponseDto> appointmentDtoList=new ArrayList();
		
		List<AppointmentDetails> allDetails= appointmentRepository.findAll();
				
		for(AppointmentDetails eachDetail:allDetails)
		{
			AppointmentResponseDto dto = AppointmentMapper.toDto(eachDetail);
			
			appointmentDtoList.add(dto);
		}
		
		return appointmentDtoList;
	}
	
	
	@Override
	public List<AppointmentResponseDto> getByDoctorId(String doctorId)
	{
		
		List<AppointmentDetails> detailsByDoctorId= appointmentRepository.findByStaffId(doctorId);
		
		List<AppointmentResponseDto> dtoList =new ArrayList();
		
		for(AppointmentDetails eachDetail:detailsByDoctorId)
		{
			AppointmentResponseDto dto = AppointmentMapper.toDto(eachDetail);
			
			dtoList.add(dto);
			
		}
		
		return dtoList;
	}
	

	
	@Override
	public AppointmentResponseDto cancel(String appointmentId)
	{
		AppointmentDetails appointment = appointmentRepository.findByAppointmentId(appointmentId)
				.orElseThrow(()-> new ResourceNotFoundException("No such appointment id :"+appointmentId));
		
		appointment.setScheduleStatus(ScheduleStatus.CANCELLED);
		
		AppointmentDetails savedAppointment = appointmentRepository.save(appointment);
		
		AppointmentResponseDto responseDto = AppointmentMapper.toDto(savedAppointment);
		
		return responseDto;
		
		
	}
	
	
}
