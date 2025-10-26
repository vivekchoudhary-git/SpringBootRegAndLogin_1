package com.vivekSpringBoot.serviceimpl;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.vivekSpringBoot.model.UserDetails;
import com.vivekSpringBoot.repository.UserDetailsRepo;
import com.vivekSpringBoot.service.UserDetailsService;

import net.bytebuddy.utility.RandomString;

@Service("userDtlsServiceImpl")
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private UserDetailsRepo userDetailsRepo;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;               // to encrypt the password
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Override
	public UserDetails createUserDetails(UserDetails userDetails,String url) {
		
		// here we are generating verfication code
		
		RandomString randomString = new RandomString();
				
		String verificationCode = randomString.make(64);
		
		userDetails.setPassword(bCryptPasswordEncoder.encode(userDetails.getPassword()));
		userDetails.setRole("ROLE_USER");                                                         //here we are hardcoding role which is not recommended
		userDetails.setEnabled(false);                                                       // we will enable user only after email verification
		userDetails.setVerification_code(verificationCode);	
		
		UserDetails savedUserDetails = userDetailsRepo.save(userDetails);
		
		sendVerifcationCodeThroughEmail(savedUserDetails,url);                   // we have called this method internally
		
		return savedUserDetails;
	}

	@Override
	public boolean isEmailAlreadyRegistered(String email) {
		
		boolean emailRegStatus = userDetailsRepo.existsByEmail(email);
		if(emailRegStatus) {
			return true;
		}
		
		return false;
	}

	@Override
	public UserDetails checkUserEmailAndPhoneno(String email, String phoneno) {
		
		UserDetails userDtls = userDetailsRepo.findByEmailAndPhoneno(email, phoneno);
		
		return userDtls;
	}

	@Override
	public UserDetails updateUserPassword(int uid, String newpassword) {
	
		UserDetails userdtls = userDetailsRepo.findById(uid).get();
		
		userdtls.setPassword(bCryptPasswordEncoder.encode(newpassword));
		
		UserDetails updatedUserDtls = userDetailsRepo.save(userdtls);
		
		return updatedUserDtls;
	}

	@Override
	public void sendVerifcationCodeThroughEmail(UserDetails userDtls, String url) {
	
		String from = "vivekchoudhary7997@gmail.com";
		String to = userDtls.getEmail();
		String subject = "Account Verfication";
		String content = "Dear [[name]],<br>"+ "please click the link below to verify your Registration:<br>"
		+ "<h3><a href=\"[[URL]]\" target=\"_self\">Verify Account</a></h3>"
		+ "Thank You,<br>"
		+ "vivekProjectTest";
		
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper=null;
		try {
			mimeMessageHelper = new MimeMessageHelper(mimeMessage,true,"UTF-8");
		} catch (MessagingException e1) {
			e1.printStackTrace();
		}
		
		try {
			mimeMessageHelper.setFrom(from);
			mimeMessageHelper.setTo(to);
			mimeMessageHelper.setSubject(subject);
			
//			content = content.replaceAll("[[name]]", userDtls.getName());                    // don't use this otherwise you will be unable to understand content in the Email  
			content = content.replace("[[name]]", userDtls.getName());
			   
			String siteUrl = url+"/verify"+"?code="+userDtls.getVerification_code();
			
//			content = content.replaceAll("[[URL]]", siteUrl);                                 // don't use this otherwise you will be unable to understand content in the Email
			content = content.replace("[[URL]]", siteUrl);
			System.out.println("content =  "+content);
			
			mimeMessageHelper.setText(content,true);          //true: This boolean flag specifies that the content is HTML. If set to false, the content is treated as plain text.
			
			javaMailSender.send(mimeMessage);
				
		} catch (MessagingException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean verificationOfRegisteredAccount(String verificationCode) {
		
		UserDetails userDtls = userDetailsRepo.findByVerification_code(verificationCode);
		
		if(userDtls != null) {
			
			userDtls.setEnabled(true);
			userDtls.setVerification_code(null);
			
			userDetailsRepo.save(userDtls);
			
			return true;
		}
		
		return false;
	}

}


// =======================  NOTES ====================================

// The provided content string is an HTML email template. It includes placeholders [[name]] and [[URL]], which should be replaced dynamically with actual values before sending the email. 
// Here’s a breakdown of the string:

// [[name]]: Placeholder for the recipient's name.
// <br>: Line break in HTML.
// [[URL]]: Placeholder for the verification link.
// <h3> and <a href>: The verification link is styled as a header (level 3), and the link opens in the same tab/window (target="_self").
// Closing: A thank-you message and signature.
