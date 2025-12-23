package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AppointmentRequestDto;
import com.example.demo.dto.AppointmentResponseDto;

import com.example.demo.service.AppointmentService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

	private final AppointmentService appointmentService;

	AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/book")
	public ResponseEntity<AppointmentResponseDto> bookAppointment(
	        @RequestBody @Valid AppointmentRequestDto appointmentRequestDto) {
		System.out.println("reached controller, appointment service!!!!");
		AppointmentResponseDto booked = appointmentService.bookAppointment(appointmentRequestDto);

		return ResponseEntity.ok(booked);

	}
	
	@PreAuthorize("hasRole('ADMIN') or hasRole('SUPERADMIN')")
	@GetMapping("/getByAppointmentId/{appointmentId}")
	public ResponseEntity<AppointmentResponseDto> getAppointmentById(@PathVariable @NotBlank String appointmentId)
	{
		 AppointmentResponseDto appointment = appointmentService.getAppointmentById(appointmentId);
		 
		 return ResponseEntity.ok(appointment);
	}
	
	@PreAuthorize("hasRole('ADMIN') or hasRole('SUPERADMIN')")
	@GetMapping("/getAll")
	public ResponseEntity<List<AppointmentResponseDto>> getAll()
	{
		List<AppointmentResponseDto> allAppointments = appointmentService.getAll();
		
		return ResponseEntity.ok(allAppointments);
	}
	
	@PreAuthorize("hasRole('ADMIN') or hasRole('SUPERADMIN')")
	@GetMapping("/getByDoctorId/{doctorId}")
	public ResponseEntity<List<AppointmentResponseDto>> getByDoctorId(@PathVariable String doctorId)
	{
		List<AppointmentResponseDto> appointmentList = appointmentService.getByDoctorId(doctorId);
		
		return ResponseEntity.ok(appointmentList); 
		
	}
	
	@PreAuthorize("hasRole('ADMIN') or hasRole('SUPERADMIN')")
	@PatchMapping("/cancel/{appointmentId}")
	public ResponseEntity<AppointmentResponseDto> cancel(@PathVariable String appointmentId)
	{
		AppointmentResponseDto cancel = appointmentService.cancel(appointmentId);
		
		return ResponseEntity.ok(cancel);
	}
	
	

}
