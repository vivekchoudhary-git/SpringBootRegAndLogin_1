package com.vivekSpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.vivekSpringBoot.model.UserDetails;

public interface UserDetailsRepo extends JpaRepository<UserDetails, Integer> {

	boolean existsByEmail(String email);                    // study about these methods online (spring data JPA)
	
	UserDetails findByEmail(String email);
	
	UserDetails findByUid(int uid);
	
	UserDetails findByEmailAndPhoneno(String email,String phoneno);
	
	@Query(value = "select * from user_details_251224 where verification_code=:verification_code",nativeQuery = true)
	UserDetails findByVerification_code(@Param("verification_code") String verification_code);
	
	
	
}
