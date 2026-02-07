package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.UserDetails;
import com.planza.events.repository.UserRegistrationRepo;

@Service
public class UserRegistrationService {
	@Autowired
	UserRegistrationRepo userRepo;
	
	@Autowired

	EmailService emails;

	public String newUserRegistration(String p_username,String p_useremail,String p_userpassword,int p_usertype)

	{
		String message= userRepo.newUser(p_username, p_useremail, p_userpassword, p_usertype);

		System.out.println(message);

		if(message.contains("|") && message!=null)

		{
			String[] split_message=message.split("\\|");

			String to=split_message[2];

			String uname=split_message[1];

			String otp=split_message[3];

			String subject = "Welcome to PlanzaEvents - Verify Your Email with OTP";

			String emailMessage = "Dear " + uname + ", <br><br>"

			        + "Thank you for registering with <strong>PlanzaEvents</strong>.<br>"

			        + "Your registration was successful! <br><br>"

			        + "To complete your registration, please verify your email using the OTP provided below:<br><br>"

			        + "<strong>OTP: " + otp + "</strong><br><br>"

			        + "This OTP is valid for 2 minutes.<br><br>"

			        + "Enjoy Celebrating!<br>"

			        + "<em>Team PlanzaEvents</em>";
			emails.sendEmail(to, subject, emailMessage);
			return split_message[0].trim();
		}
		else
		{

			return message;	

		}

	}
	
	public  String loginValidation(String p_userremail,String p_userpassword){
	return userRepo.userValidation(p_userremail, p_userpassword);
		
	}
	
	public List<UserDetails> showAllUser(){
		return userRepo.viewAllUsers();
	}
	
	public List<UserDetails> showUserByID(){
		return userRepo.getUserByID(0);
	}
	
	public Page<UserDetails> showAllUser_Paginated(int Page,int size){
		List<UserDetails> result= userRepo.viewAllUsers();
		Pageable pageable=PageRequest.of(Page, size);
		int start =(int) pageable.getOffset();
		int end=Math.min(start + pageable.getPageSize(), result.size());
		
		
		if(start>=result.size()) {
			return new PageImpl<UserDetails>(List.of(),pageable,result.size());
		}
		List<UserDetails> paginatedresult=result.subList(start, end);
		
		return new PageImpl<UserDetails>(paginatedresult,pageable,result.size());
		
	}
	
	
	public String otpverify(String p_useremail,int p_otpvalue) {
		return userRepo.verifyotp(p_useremail, p_otpvalue);
	}
	 
	public String loginverify(String p_useremail, String p_userpassowrd) {
		return userRepo.verifylogin(p_useremail, p_userpassowrd);
	}
	
	
}