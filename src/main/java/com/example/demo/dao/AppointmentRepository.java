package com.example.demo.dao;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.enumType.SlotType;
import com.example.demo.model.AppointmentDetails;

public interface AppointmentRepository extends JpaRepository<AppointmentDetails,String>
{

	boolean existsByStaffIdAndDateOfAppointmentAndSloteType(String staffId,
	        LocalDate dateOfAppointment,
	        SlotType sloteType);
	
	boolean existsByPatientIdAndDateOfAppointmentAndSloteType(
	        String patientId,
	        LocalDate dateOfAppointment,
	        SlotType sloteType
	);
	
	public Optional<AppointmentDetails> findByAppointmentId(String appointmentId);
	
	public List<AppointmentDetails> findByStaffId(String doctorId);

	
}
