package com.vivekSpringBoot.securityconfig;

// here UserDetailsService is spring security interface

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.repository.UserDetailsRepo;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private UserDetailsRepo userDetailsRepo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		com.vivekSpringBoot.model.UserDetails userDtls = userDetailsRepo.findByEmail(email);
		
		if(userDtls != null) {
			
			return new CustomUserDetails(userDtls);
		}
		
		throw new UsernameNotFoundException("user not found");
	}

}
