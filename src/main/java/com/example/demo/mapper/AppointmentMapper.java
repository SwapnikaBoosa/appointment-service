package com.example.demo.mapper;

import java.time.LocalDate;

import com.example.demo.dto.AppointmentRequestDto;
import com.example.demo.dto.AppointmentResponseDto;
import com.example.demo.enumType.SlotType;
import com.example.demo.model.AppointmentDetails;

public class AppointmentMapper 
{

	
	//convert   RequestDTO to Entity
	public static AppointmentDetails toEntity(AppointmentRequestDto requestDto)
	{
		if(requestDto==null)
		{
			return null;
		}
		
		return AppointmentDetails.builder()
				.staffId(requestDto.getStaffId())
				.patientId(requestDto.getPatientId())
				.dateOfAppointment(requestDto.getDateOfAppointment())
				.sloteType(requestDto.getSlotType())
				.build();	
	}
	
	//convert Entity to Response DTO
	public static AppointmentResponseDto toDto(AppointmentDetails appointmentDetails)
	{
		if(appointmentDetails==null)
		{
			return null;
		}
		return AppointmentResponseDto.builder()
				.appointmentId(appointmentDetails.getAppointmentId())
				.staffId(appointmentDetails.getStaffId())
				.patientId(appointmentDetails.getPatientId())
				.dateOfAppointment(appointmentDetails.getDateOfAppointment())
				.slotType(appointmentDetails.getSloteType())
				.notes(appointmentDetails.getNotes())
				.active(appointmentDetails.isActive())
				.scheduleStatus(appointmentDetails.getScheduleStatus())
				.build();
		
	}

}
