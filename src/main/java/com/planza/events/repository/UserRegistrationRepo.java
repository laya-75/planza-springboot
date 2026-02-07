package com.planza.events.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.planza.events.DTO.UserDetails;
import com.planza.events.entity.UserRegistration;

@Repository

public interface UserRegistrationRepo extends JpaRepository<UserRegistration, Integer> 


{

	@Procedure(procedureName  = "new_registration")

	public String newUser( String p_username, String p_useremail, String p_userpassword,int p_usertype);

	@Procedure(procedureName = "ValidateUser")
	public String userValidation(String p_useremail, String p_userpassword);
	
	@Query(value="call getallusers()" , nativeQuery = true)
	public List<UserDetails> viewAllUsers();
	
	@Query(value="call getByuserid(:id)", nativeQuery = true)
	public List<UserDetails>getUserByID(@RequestParam("id")int userid);
	
	
	@Procedure(procedureName="otpverify")
	public String verifyotp(@Param("p_useremail") String p_useremail,
    @Param("p_otpvalue") int p_otpvalue);
	
	
	@Procedure(procedureName="login_verify")
	public String verifylogin(@Param("p_useremail")String p_useremail,
								@Param("p_userpassword")String p_userpassword);
	
	

	
}
