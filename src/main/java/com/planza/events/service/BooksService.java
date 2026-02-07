package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.BooksDTO;
import com.planza.events.repository.BookRepo;

	@Service
	public class BooksService {
		
		@Autowired
		BookRepo bookRepo ;
		
		public List<BooksDTO>showAllBooks(){
			return bookRepo.viewAllBooks();
		}
	}
	

	

