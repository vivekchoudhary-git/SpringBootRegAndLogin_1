package com.vivekSpringBoot.controller;

// use password value = 1234 to login as password is saved in encrypted form in database table.

import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.vivekSpringBoot.model.UserDetails;
import com.vivekSpringBoot.service.UserDetailsService;

import antlr.StringUtils;
import net.bytebuddy.utility.RandomString;

@Controller
@RequestMapping
public class HomeController {

	@Autowired
	@Qualifier("userDtlsServiceImpl")
	private UserDetailsService userDetailsService;
	
	@GetMapping("/")
	public String openHomePage() {
		
		return "index";
	}
	
	@GetMapping("/signin")
	public String openIndexPage() {
		
		return "login";
	}
	
	@GetMapping("/register")
	public String openRegisterPage(@ModelAttribute(name = "userbind") UserDetails userDetails,HttpSession session) {
		
	//	session.removeAttribute("regstatus");             // to empty the regstatus value
		
		return "register";
	}
	
	@PostMapping("/createUser")
	public String createUser(@ModelAttribute(name = "userbind") UserDetails userDetails,HttpSession session,HttpServletRequest request) {
		
		String beforeURL = request.getRequestURL().toString();
		// url will be like= http://localhost:8080/createUser
		System.out.println("beforeURL =  "+beforeURL);
		System.out.println("getServletPath =  "+request.getServletPath());
		
		// we need to remove createUser from above URL
		
		// request.getServletPath() this method would give request mapping name i.e createUser
		
		String url = beforeURL.replaceAll(request.getServletPath(), "");
		// url will be like= http://localhost:8080
		System.out.println("URL at home controller is =  "+url);
		
		boolean emailRegStatus = userDetailsService.isEmailAlreadyRegistered(userDetails.getEmail());
		if(emailRegStatus) {
			session.setAttribute("regstatus", "user already registered");
		}else
		{
		
		UserDetails createdUserDetails = userDetailsService.createUserDetails(userDetails,url);
		
		if(createdUserDetails != null) {
		session.setAttribute("regstatus", "user registered successfully");
		
		}else
		{
			session.setAttribute("regstatus", "user registration is failed");
		}
		}
		
	//	return "register";                                 // dont use this otherwise register page would not refresh and will save old data
		return "redirect:/register";            // recommended by becoder youtube 
	}
	
	
	@GetMapping("/forgotpass")
	public String loadForgotPassword() {
		
		return "forgot_pass";
	}
	
	@GetMapping("/changepass")
	public String loadChangePassword(@RequestParam("username") String email,@RequestParam("phoneno") String phoneno,HttpSession session,Model model) {
		
		UserDetails userDtls = userDetailsService.checkUserEmailAndPhoneno(email, phoneno);
		System.out.println("Homecontroller userDtls "+userDtls);
		
		if(userDtls != null) {
			
			model.addAttribute("uid", userDtls.getUid());
			return "passchange";
			
		}else {
			
		session.setAttribute("passmessage", "Username or Phone number is invalid");
		}
		
		return "redirect:/forgotpass";
	}
	
	@PostMapping("/newpass")
	public String updateNewPassword(@RequestParam("newpassword") String newpassword,@RequestParam("confirmpassword") String confirmpassword,@RequestParam("uid") String uid,HttpSession session) {
		
		String uidd = uid.trim();
		
		System.out.println("check uid =  "+uidd);
		
		if(newpassword.equals(confirmpassword)) {
			
			UserDetails updatedUserDtls = userDetailsService.updateUserPassword(Integer.parseInt(uidd), newpassword);
			
			if(!ObjectUtils.isEmpty(updatedUserDtls)) {
				session.setAttribute("newpassmsg", "your password has been changed successfully");
				
				return "passchange";
			}else
			{
                session.setAttribute("newpassmsg", "Internal Server Error.........Sorry for inconvienance");
				
				return "passchange";
			}
			
		}else
		{
			session.setAttribute("newpassmsg", "please confirm your new password");
			
			return "passchange";
		}
		
	}
	
	@GetMapping("/verify")
	public String verifyRegisteredUser(@RequestParam("code") String verificationCode) {
		
		System.out.println("verifcation code from email =  "+verificationCode);
		
		boolean verificationStatus = userDetailsService.verificationOfRegisteredAccount(verificationCode);
		
		if(verificationStatus) {
			
			return "verificationSuccess";
		}
		
		return "verificationFailure";
	}
	
		
}


// ========================== NOTE =========================================

// use RedirectAttributes  instead of HttpSession for regstatus    (recommended by chatGPT)

// redirectAttributes.addFlashAttribute("regstatus", "user already registered");

// redirectAttributes.addFlashAttribute("regstatus", "user registered successfully");

// refer MS Word document name RedirectAttributes (Spring Boot) for detailed description