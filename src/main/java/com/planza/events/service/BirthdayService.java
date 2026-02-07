package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.BirthdayDTO;

import com.planza.events.repository.BirthdayRepo;


@Service
public class BirthdayService {
	@Autowired
	BirthdayRepo birthdayRepo ;
	
	public List<BirthdayDTO>showAllcategory(){
		return birthdayRepo.viewAllCategory();
	}
	
}
