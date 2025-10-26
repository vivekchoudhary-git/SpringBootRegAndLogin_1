package com.vivekSpringBoot.controller;

import java.security.Principal;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vivekSpringBoot.model.UserDetails;
import com.vivekSpringBoot.repository.UserDetailsRepo;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserDetailsRepo userDetailsRepo;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@GetMapping("/")
	public String openUserHome() {
		
		return "user/home";                           // notice this
	}
	
	@ModelAttribute                                       // Note from this method we can get data in any jsp page(eg. through Model)
	public void getUserDetails(Principal p , Model m) {
		
		String userEmail = p.getName();
		
		UserDetails userDtls = userDetailsRepo.findByEmail(userEmail);
		
		m.addAttribute("userData", userDtls);
		
	}
	
	@GetMapping("/changePassword")
	public String changeUserPassword() {
		
		return "user/change_pass";
	}
	
	@GetMapping("/updatePassword")
	public String updateUserPassword(@RequestParam("oldpass") String oldpass,@RequestParam("newpass") String newpass,Principal p,HttpSession session) {
		
		String userEmail = p.getName();
		
		UserDetails userDtls = userDetailsRepo.findByEmail(userEmail);
		
		boolean matchStatus = bCryptPasswordEncoder.matches(oldpass, userDtls.getPassword());
		
		if(matchStatus) {
			
			userDtls.setPassword(bCryptPasswordEncoder.encode(newpass));
			com.vivekSpringBoot.model.UserDetails userDetails= userDetailsRepo.save(userDtls);
			session.setAttribute("message", "Your password has been changed Successfully");
		}else
		{
			session.setAttribute("message", "Your have entered Wrong Password");
			System.out.println("You have entered Wrong Password");
		}
		
		System.out.println("User Email  "+userEmail);
		System.out.println("old password = "+oldpass+"  new password = "+newpass);
		
		return "redirect:/user/changePassword";
	}
	
}


// ====================== NOTE ===============================

// Principal holds the data of Login Credentials.
