package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.ProductsDTO;

import com.planza.events.repository.ProductsRepo;


@Service
public class ProductsService {

	@Autowired
	ProductsRepo productRepo ;
	
	public List<ProductsDTO> showAllcategory(){
		return productRepo.viewAllCategory();
	}
}
