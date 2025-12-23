package com.example.demo.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.dto.StaffDetailsResponseDto;
import com.example.demo.feign.StaffFeignClient;

@Component
public class SecurityUserDetailsService implements UserDetailsService 
{
	@Autowired
    private StaffFeignClient staffFeignClient;

	@Value("${staff.service.url}")
	private String staffServiceUrl;

	 UserDetails internalUser ;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
    	 System.out.println("[UserDetailsService] loadUserByUsername() called with username: " + username);

    	
    	 
        if("APPOINTMENT-SERVICE".equals(username))
        {
        	System.out.println(" [UserDetailsService] Detected INTERNAL SERVICE user");	
        	// This is not a real user, so we don’t look in DB.
        	List<GrantedAuthority> authoritiesBySpring = new ArrayList<>();
        	
        	 authoritiesBySpring.add(new SimpleGrantedAuthority("INTERNAL_SERVICE"));
        	
        	  internalUser = User.builder()
                     .username("APPOINTMENT-SERVICE")
                     .password("") 
                     .authorities(authoritiesBySpring)
                     .build();

             System.out.println(" [UserDetailsService] Returning internal user with authorities: " + internalUser.getAuthorities());
             return internalUser; 

        }
        else
        {
        	
        	//String url= staffServiceUrl+"/staff/internal/ViewStaffDetailsById/"+username;
        	
        	//StaffDetailsResponseDto staffDetails = restTemplate.getForObject(url,StaffDetailsResponseDto.class) ;
        	
        	StaffDetailsResponseDto staffDetails = staffFeignClient.getStaffDetails(username);
        	
        	if (staffDetails == null) 
        	{
        		System.out.println("[UserDetailsService] No staff found for ID: " + username);
	            throw new UsernameNotFoundException("User not found with staffId: " + username);
	        }
        	 System.out.println("[UserDetailsService] Found staff: " + staffDetails.getFirstName() +" | Role: " + staffDetails.getRole());
	        List<GrantedAuthority> authoritiesBySpring = new ArrayList<>();

	        authoritiesBySpring.add(new SimpleGrantedAuthority("ROLE_" + staffDetails.getRole()));
	        
	        System.out.println("[UserDetailsService] Authorities created: " + authoritiesBySpring);

	        UserDetails springUser= User.builder()
	        		.username(staffDetails.getStaffId())
	        		.password("")
	                .authorities(authoritiesBySpring)
	                .build();
	        System.out.println(" [UserDetailsService] Final UserDetails created: " 
                    + springUser.getUsername() + " | Authorities: " + springUser.getAuthorities());

            return springUser;
	    }
       
    }
   
    

}
