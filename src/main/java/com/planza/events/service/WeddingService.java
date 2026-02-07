package com.planza.events.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.WeddingDTO;
import com.planza.events.repository.WeddingRepo;

@Service
public class WeddingService {
	@Autowired
	WeddingRepo weddingRepo ;
	
	public List<WeddingDTO>showAllcategory(){
		return weddingRepo.viewAllCategory();
	}
	
	public WeddingDTO getWeddingById(Long id) {
		return weddingRepo.findWeddingById(id);
	}

}
