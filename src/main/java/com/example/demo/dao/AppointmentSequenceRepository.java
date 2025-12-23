package com.example.demo.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.AppointmentSequence;

import jakarta.persistence.LockModeType;

public interface AppointmentSequenceRepository extends JpaRepository<AppointmentSequence,String>
{

	
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT a from AppointmentSequence a where a.date= :date")
	public  Optional<AppointmentSequence> findByDate(@Param("date") String date);
	
}
