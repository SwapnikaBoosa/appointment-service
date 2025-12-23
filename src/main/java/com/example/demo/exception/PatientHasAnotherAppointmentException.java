package com.example.demo.exception;


public class PatientHasAnotherAppointmentException extends RuntimeException
{
public PatientHasAnotherAppointmentException(String message)
{
	super(message);
}
	
}
