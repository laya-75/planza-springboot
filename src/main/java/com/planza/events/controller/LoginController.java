package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.LoginDTO;
import com.planza.events.service.BirthdayService;
import com.planza.events.service.LoginService;

@RestController
@CrossOrigin(origins = "*")
public class LoginController {
	@Autowired
	LoginService loginService;
	@PostMapping("/login")

	public List<LoginDTO> get_all_users(@RequestParam String p_useremail,
										@RequestParam String p_userpassword)
	{
		return loginService.showUser();
	}
	
	@GetMapping("/verifyuser")
	public String verify_login(@RequestParam String p_useremail,
										@RequestParam String p_userpassword)
	{
		return loginService.loginverify(p_useremail, p_userpassword);
	}
	
	
}
