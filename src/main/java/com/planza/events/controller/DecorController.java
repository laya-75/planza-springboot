package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.DecorDTO;
import com.planza.events.service.BirthdayService;
import com.planza.events.service.DecorService;

@RestController
@CrossOrigin
public class DecorController {

	@Autowired
	DecorService decorService;
	@GetMapping("/geteventdecor")

	public List<DecorDTO> get_all_category()
	{
		return decorService.showAllcategory();
	}
}
