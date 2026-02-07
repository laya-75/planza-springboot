package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.ProductsDTO;

import com.planza.events.service.ProductsService;


@RestController
@CrossOrigin
public class ProductsController {
	@Autowired
	ProductsService productService;
	@GetMapping("/getproductevents")

	public List<ProductsDTO> get_all_category()
	{
		return productService.showAllcategory();
	}
}
