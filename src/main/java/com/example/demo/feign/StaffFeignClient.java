package com.example.demo.feign;



import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.config.FeignInternalConfig;
import com.example.demo.dto.StaffDetailsResponseDto;
import com.example.demo.enumType.SlotType;


@FeignClient(
		name="STAFF-SERVICE" , 
		configuration= FeignInternalConfig.class
		)
public interface StaffFeignClient
{
	@GetMapping("/staff/internal/ViewStaffDetailsById/{staffId}")
	StaffDetailsResponseDto getStaffDetails(@PathVariable String staffId);
	
	@GetMapping("/doctorSchedule/isDoctorAvailable/{staffId}/{date}/{type}")
	Boolean isDoctorAvailable(@PathVariable String staffId ,@PathVariable String date, @PathVariable SlotType type);

}
