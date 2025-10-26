package com.vivekSpringBoot.service;

import javax.mail.MessagingException;

import com.vivekSpringBoot.model.UserDetails;

public interface UserDetailsService {

	UserDetails createUserDetails(UserDetails userDetails,String url);
	
	boolean isEmailAlreadyRegistered(String email);
	
	UserDetails checkUserEmailAndPhoneno(String email,String phoneno);
	
	UserDetails updateUserPassword(int uid,String newpassword);
	
	void sendVerifcationCodeThroughEmail(UserDetails userDtls,String url);
	
	boolean verificationOfRegisteredAccount(String verificationCode);
	
}
