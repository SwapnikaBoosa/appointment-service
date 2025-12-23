package com.example.demo.exception;

public class DownstreamServiceException extends RuntimeException
{
//Your service tried to call another internal service , but THAT service failed.
	public DownstreamServiceException(String message)
	{
		super(message);
	}
}
