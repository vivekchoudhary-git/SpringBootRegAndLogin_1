package com.vivekSpringBoot.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Entity
@Table(name = "user_details_251224")
// @Component                              // checking   // this is not required
public class UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int uid;
	private String name;
	private String email;
	private String address;
	private String qualification;
	private String password;
	private String phoneno;
	
	private String role;
	private boolean account_non_locked;             // Note: by default false value gets stored in database table
	private boolean enabled;                        // Note: by default false value gets stored in database table
	private String verification_code;               // try to avoid such field naming style
	
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
	
	public boolean isAccount_non_locked() {
		return account_non_locked;
	}
	
	public void setAccount_non_locked(boolean account_non_locked) {
		this.account_non_locked = account_non_locked;
	}
	
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public String getVerification_code() {
		return verification_code;
	}
	public void setVerification_code(String verification_code) {
		this.verification_code = verification_code;
	}
	
	
	@Override
	public String toString() {
		return "UserDetails [uid=" + uid + ", name=" + name + ", email=" + email + ", address=" + address
				+ ", qualification=" + qualification + ", password=" + password + ", phoneno=" + phoneno + ", role="
				+ role + ", account_non_locked=" + account_non_locked + ", enabled=" + enabled + ", verification_code="
				+ verification_code + "]";
	}
	
		
}
