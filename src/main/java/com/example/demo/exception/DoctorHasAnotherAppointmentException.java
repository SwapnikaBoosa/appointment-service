package com.example.demo.exception;


public class DoctorHasAnotherAppointmentException extends RuntimeException
{

	public DoctorHasAnotherAppointmentException(String message)
	{
		super(message);
	}
	
}
