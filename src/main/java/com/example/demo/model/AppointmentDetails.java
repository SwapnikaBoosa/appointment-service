package com.example.demo.model;

import java.time.LocalDate;

import com.example.demo.enumType.ScheduleStatus;
import com.example.demo.enumType.SlotType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class AppointmentDetails 
{

	@Id
	@Column(name = "appointment_id")
	private String appointmentId;
	
	@Column(name = "staff_id")
	private String staffId;
	
	@Column(name = "patient_id")
	private String patientId;
	
	@Column(name = "date_of_appointment")
	private LocalDate dateOfAppointment;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "slote_type") 
	private SlotType  sloteType;
	
	@Column(name = "notes")
	private String notes;
	
	@Column(name = "active") 
	private  boolean active;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "schedule_status")
	private ScheduleStatus scheduleStatus;
	
	
		
}
