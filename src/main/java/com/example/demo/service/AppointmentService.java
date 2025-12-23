package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.AppointmentRequestDto;
import com.example.demo.dto.AppointmentResponseDto;

public interface AppointmentService 
{

	public AppointmentResponseDto bookAppointment(AppointmentRequestDto appointmentRequestDto) ;
	
	public AppointmentResponseDto getAppointmentById(String appointmentId);
	
	public List<AppointmentResponseDto> getAll();
	
	public List<AppointmentResponseDto> getByDoctorId(String doctorId);
	
	public AppointmentResponseDto cancel(String appointmentId);
}
