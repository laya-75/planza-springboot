package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.BirthdayDTO;

import com.planza.events.service.BirthdayService;

@RestController
@CrossOrigin
public class BirthdayController {
	
	@Autowired
	BirthdayService birthdayService;
	@GetMapping("/getbirthday")

	public List<BirthdayDTO> get_all_category()
	{
		return birthdayService.showAllcategory();
	}
}
