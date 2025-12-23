package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.security.JwtService;

import feign.RequestInterceptor;



@Configuration
public class FeignInternalConfig 
{
	@Autowired
	JwtService jwtService;
	
	@Bean
	public RequestInterceptor requestInterceptor()
	{
		
		//generating internal token for internal service call and then add that token in headers
		 return requestTemplate ->{
			 //Generate a new INTERNAL token
			
			 String token = jwtService.generateInternalToken("APPOINTMENT-SERVICE");
			  System.out.println("[FeignternalConfig] Attaching internal token: " + token.substring(0, 25) + "...");
			
			 //  Add it to the HTTP headers
			  requestTemplate.header("Authorization", "Bearer "+token) ;
		 };
	}

}
