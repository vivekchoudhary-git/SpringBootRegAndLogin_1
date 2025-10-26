package com.vivekSpringBoot.securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	
	@Autowired
	private AuthenticationSuccessHandler customSuccessHandler;
	
	@Bean
	public UserDetailsService getUserDetailsServiceBean() {
		
		return new com.vivekSpringBoot.securityconfig.UserDetailsServiceImpl();              
	}
	
	@Bean
	public BCryptPasswordEncoder getBCryptPasswordEncoderBean() {
		
		return new BCryptPasswordEncoder();
	}
	
	public DaoAuthenticationProvider getDaoAuthenticationProviderBean() {
		
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		
		daoAuthenticationProvider.setUserDetailsService(getUserDetailsServiceBean());
		daoAuthenticationProvider.setPasswordEncoder(getBCryptPasswordEncoderBean());
		
		return daoAuthenticationProvider;
	}
	
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		
		auth.authenticationProvider(getDaoAuthenticationProviderBean());
		
	}

	@Override
	protected void configure(HttpSecurity httpsecurtiy) throws Exception {
		
		// Method-1 suggested by becoder youtube
		
//		httpsecurtiy.authorizeRequests().antMatchers("/admin/**").hasRole("ADMIN").antMatchers("/user/**")
//		.hasRole("USER").antMatchers("/**").permitAll().and().formLogin().loginPage("/signin")
//		.loginProcessingUrl("/login").defaultSuccessUrl("/user/").and().csrf().disable();
		
		
		// Method-2  below code is suggested by chatGPT (here we are sending logout=true to display message at login.jsp page)
		
//		httpsecurtiy.authorizeRequests().antMatchers("/admin/**").hasRole("ADMIN").antMatchers("/user/**")
//		.hasRole("USER").antMatchers("/**").permitAll().and().formLogin().loginPage("/signin")
//		.loginProcessingUrl("/login").defaultSuccessUrl("/user/").and()
//		.logout().logoutUrl("/logout").logoutSuccessUrl("/signin?logout=true").and()
//		.csrf().disable();
		
	
		// Method-3 here we have shown how to add more roles(eg. TEACHER) and how to define home page for different roles(using successHandler)
		
		httpsecurtiy.authorizeRequests().antMatchers("/admin/**").hasRole("ADMIN").antMatchers("/user/**")
		.hasRole("USER").antMatchers("/teacher/**").access("hasRole('ROLE_TEACHER')")
		.antMatchers("/**").permitAll().and().formLogin().loginPage("/signin")
		.loginProcessingUrl("/login").successHandler(customSuccessHandler).and()
		.logout().logoutUrl("/logout").logoutSuccessUrl("/signin?logout=true").and()
		.csrf().disable();
		
		
	}

	
	
}


// ====================== NOTES =============================

// ---- Authorization Rules:

// Requests to URLs starting with /admin/** require the user to have the role ADMIN.
// Requests to URLs starting with /user/** require the role USER.
// All other URLs (/**) are accessible to everyone (no authentication required).

// ---- Login Configuration:

// Custom login page is at /signin.
// The login form submits credentials to /login (handled by Spring Security automatically).
// After successful login, users are redirected to /user/.


// ----- Disable CSRF:

// Cross-Site Request Forgery (CSRF) protection is disabled, likely for simplicity during development. (Note: This should be enabled in production for security reasons.)



