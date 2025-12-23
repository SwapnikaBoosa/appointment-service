package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.enumType.ScheduleStatus;
import com.example.demo.enumType.SlotType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponseDto 
{
   private String appointmentId;
	
	private String staffId;
	
	private String staffName;
	
	private String patientId;
	
	private String patientName;
	
	private LocalDate dateOfAppointment;
	
	private SlotType  slotType;
	
	private String notes;
	
	private  boolean active;
	
	private ScheduleStatus scheduleStatus;

}
