package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


import com.planza.events.DTO.WeddingDTO;
import com.planza.events.service.WeddingService;

@RestController
@CrossOrigin
public class WeddingController {
	@Autowired
	WeddingService weddingService;
	@GetMapping("/getwedcategory")
	public List<WeddingDTO> get_all_category()
	{
		return weddingService.showAllcategory();
	}
	
	@GetMapping("/getwedding/{id}")
	public WeddingDTO get_wedding_by_id(@PathVariable Long id)
	{
		return weddingService.getWeddingById(id);
	}
	
}
