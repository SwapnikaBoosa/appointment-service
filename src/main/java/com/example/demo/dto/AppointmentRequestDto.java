package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.enumType.SlotType;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AppointmentRequestDto 
{
	@NotNull(message = "staffId is required")
	private String staffId;
	
	@NotNull(message = "patientId is required")
	private String patientId;
	
	@NotNull(message = "dateOfAppointment is required")
	@FutureOrPresent(message = "date must be today or future")
	private LocalDate dateOfAppointment;
	
	@NotNull(message = "slotType is required")
	private SlotType  slotType;
	

}
