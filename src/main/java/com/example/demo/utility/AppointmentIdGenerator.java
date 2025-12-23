package com.example.demo.utility;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.AppointmentSequenceRepository;
import com.example.demo.model.AppointmentSequence;



@Component
public class AppointmentIdGenerator 
{
	@Autowired
	private AppointmentSequenceRepository  appointmentSequenceRepository;
	
	@Transactional
	public String generateAppointmentId()
	{
		String today = LocalDate.now().toString();
		
		int next;
		
		Optional<AppointmentSequence> opt =  appointmentSequenceRepository.findByDate(today);
		
		AppointmentSequence appointmentSequence ;
		
		if(opt.isPresent())
		{
		  appointmentSequence = opt.get();
		  
		  Integer lastSeq = appointmentSequence.getLastSeq();
		  
		   next=lastSeq+1;
			
		   appointmentSequence.setLastSeq(next);
			
		}
		else
		{
			appointmentSequence=new AppointmentSequence();
			next=1;
			appointmentSequence.setDate(today);
			appointmentSequence.setLastSeq(next);
				
		}
		appointmentSequenceRepository.save(appointmentSequence);
		return today+"-"+String.format("%06d", next);
		
	}
	
		
		
		
}
	

