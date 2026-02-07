package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.planza.events.DTO.UserDetails;
import com.planza.events.service.UserRegistrationService;

@CrossOrigin	(origins="*")
@RestController
public class UserRegistrationController {
	
	@Autowired
	UserRegistrationService userService;

@PostMapping("/newuser")
public String newAddition(@RequestParam String v_username, @RequestParam String v_useremail,@RequestParam String v_userpassword,@RequestParam int v_usertype) 
	{
	return userService.newUserRegistration(v_username, v_useremail, v_userpassword, v_usertype);
	}

@PostMapping("/validlogin")
public ResponseEntity<String> loginvalidate(@RequestParam String v_useremail, String v_userpassword) {
	String message=userService.loginValidation(v_useremail, v_userpassword);
	if(message.startsWith("AV:")) {
		String[] m =message.split(":");
		return ResponseEntity.status(HttpStatus.OK).body(m[1]);
	}
	else if (message.startsWith("EX:")) {
		String[] m =message.split(":");
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(m[1]);
	}
	else if(message.startsWith("NV:")){
		String[] m =message.split(":");
		return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(m[1]);
	}
	else if(message.startsWith("UE:")){
		String[] m =message.split(":");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(m[1]);
	}
	else if(message.startsWith("IP:")){
		String[] m =message.split(":");
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(m[1]);
	}
	else {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
	}
	
}
@GetMapping("/getallusers")
public List<UserDetails>displayUsers(){
	return userService.showAllUser();
}
@GetMapping("/getuserbyId")
public List<UserDetails>userId(){
	return userService.showUserByID();
}

@GetMapping("/viewAlluserspaginated")
public Page<UserDetails> get_paginated_users(@RequestParam(defaultValue = "0")int page,
											@RequestParam(defaultValue = "5")int size){
	return userService.showAllUser_Paginated(page, size);
											};

 
@PostMapping("/verifyOTP")
public String checkOTP(@RequestParam String p_useremail,
					   @RequestParam int p_otpvalue) {
	return userService.otpverify(p_useremail, p_otpvalue);
													}
 
@PostMapping("/loginverification")
public String checklogin(@RequestParam String p_useremail,
						 @RequestParam String p_userpassword) {
	return userService.loginverify(p_useremail, p_userpassword);
}


}




