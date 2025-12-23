package com.example.demo.exception;

public class DoctorInActiveException extends RuntimeException
{

	public DoctorInActiveException(String message)
	{
	   super(message);
	}

}
