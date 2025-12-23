package com.example.demo.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class GlobalExceptionHandler 
{

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException e)
	{
		ErrorResponse response =new ErrorResponse(
				"NOT_FOUND",
				e.getMessage(),
				null);
	
	
	    return ResponseEntity
	    		.status(HttpStatus.NOT_FOUND)
	    		.body(response);
	
	}
	
	@ExceptionHandler(DownstreamServiceException.class)
	public ResponseEntity<ErrorResponse> downstreamIssue(DownstreamServiceException e)
	{
		ErrorResponse response =new ErrorResponse(
				"DOWNSTREAM_ERROR",
				 e.getMessage(),
				null);
		 return ResponseEntity
				 .status(HttpStatus.SERVICE_UNAVAILABLE)
				 .body(response);
	}
	
	@ExceptionHandler(DoctorNotAvailableOnDateAndSlotException.class)
	public ResponseEntity<ErrorResponse> doctorNotAvailable(DoctorNotAvailableOnDateAndSlotException e)
	{
		ErrorResponse response =new ErrorResponse(
				"DOCTOR_NOT_AVAILABLE",
				 e.getMessage(),
				null);
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				 .body(response);
	}
	
	
	
	@ExceptionHandler(DoctorHasAnotherAppointmentException.class)
	public ResponseEntity<ErrorResponse> doctorHasAnotherAppointmentException(DoctorHasAnotherAppointmentException e)
	{
		ErrorResponse response =new ErrorResponse(
				"DOCTOR_HAS_ANOTHER_APPOINTMENT",
				 e.getMessage(),
				null);
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				 .body(response);
	}
	
	
	
	@ExceptionHandler(PatientHasAnotherAppointmentException.class)
	public ResponseEntity<ErrorResponse> patientHasAnotherAppointmentException(PatientHasAnotherAppointmentException e)
	{
		ErrorResponse response =new ErrorResponse(
				"PATIENT_HAS_ANOTHER_APPOINTMENT",
				 e.getMessage(),
				null);
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				 .body(response);
	}
	
	@ExceptionHandler(NotADoctorException.class)
	public ResponseEntity<ErrorResponse> handleNotADoctor(NotADoctorException e)
	{
		ErrorResponse response =new ErrorResponse(
				"NOT_DOCTOR",
				 e.getMessage(),
				 null);
		 return ResponseEntity
				 .status(HttpStatus.BAD_REQUEST)
				 .body(response);
	}
	
	@ExceptionHandler(DoctorInActiveException.class)
	public ResponseEntity<ErrorResponse> handleInActiveADoctor(DoctorInActiveException e)
	{
		ErrorResponse response =new ErrorResponse(
				"DOCTOR_INACTIVE",
				 e.getMessage(),
				 null);
		 return ResponseEntity
				 .status(HttpStatus.BAD_REQUEST)
				 .body(response);
	}
	

	
}
