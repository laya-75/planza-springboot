package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.DecorDTO;
import com.planza.events.repository.BirthdayRepo;
import com.planza.events.repository.DecorRepo;

@Service
public class DecorService {
	@Autowired
	DecorRepo decorRepo ;
	
	public List<DecorDTO>showAllcategory(){
		return decorRepo.viewAllCategory();
	}
}
