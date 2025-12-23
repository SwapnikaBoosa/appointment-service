package com.example.demo.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.config.FeignInternalConfig;
import com.example.demo.dto.PatientDetailsResponseDto;

@FeignClient(
		name="PATIENT-SERVICE",
		configuration=FeignInternalConfig.class
		)
public interface PatientFeignClient {
	@GetMapping("/patient/getPatientDetailsById/{patientId}")
	PatientDetailsResponseDto getPatientDetailsById(@PathVariable String patientId);
	

}
