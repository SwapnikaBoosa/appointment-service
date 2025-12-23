package com.example.demo.exception;

public class DoctorNotAvailableOnDateAndSlotException extends RuntimeException
{
	
	public DoctorNotAvailableOnDateAndSlotException(String message)
	{
		super(message);
	}

}
