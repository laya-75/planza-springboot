package com.planza.events.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.BookingDTO;

import com.planza.events.repository.BookingRepo;

@Service
public class BookingService {
	@Autowired
	BookingRepo bookingRepo ;
	
	public List<BookingDTO>showAllBookings(){
		return bookingRepo.viewAllBookings();
	}
	
	public BookingDTO createBooking(BookingDTO bookingDTO) {
		return bookingRepo.save(bookingDTO);
	}
	
	public void deleteBooking(Long id) {
		bookingRepo.deleteById(id);
	}
}
