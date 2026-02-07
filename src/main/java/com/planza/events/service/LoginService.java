package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.LoginDTO;
import com.planza.events.repository.BirthdayRepo;
import com.planza.events.repository.LoginRepo;

@Service
public class LoginService {
	@Autowired
	LoginRepo loginRepo ;
	
	public List<LoginDTO>showUser(){
		return null;
	}
	
	public String loginverify(String useremail,String userpassword)
	{
		String message = loginRepo.verify_user_login(useremail, userpassword);
		return message;
	}
}
