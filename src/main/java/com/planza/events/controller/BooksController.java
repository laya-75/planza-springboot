package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.BooksDTO;
import com.planza.events.service.BooksService;


	@RestController
	@CrossOrigin

	public class BooksController {

		@Autowired

		BooksService bookService;

	
		@GetMapping("/getbooks")

		public List<BooksDTO> get_all_books()

		{

			return bookService.showAllBooks();

		}

}

