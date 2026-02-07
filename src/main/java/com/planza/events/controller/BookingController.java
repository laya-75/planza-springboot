package com.planza.events.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.planza.events.DTO.BirthdayDTO;
import com.planza.events.DTO.BookingDTO;
import com.planza.events.service.BirthdayService;
import com.planza.events.service.BookingService;

@RestController
@CrossOrigin

public class BookingController {
	@Autowired
	BookingService bookingService;
	@GetMapping("/getbookings")
	public List<BookingDTO> get_all_bookings()
	{
		return bookingService.showAllBookings();
	}
	
	@PostMapping("/createbooking")
	public ResponseEntity<String> create_booking(@RequestBody BookingDTO bookingDTO)
	{
		try {
			bookingService.createBooking(bookingDTO);
			return ResponseEntity.ok("Booking created successfully!");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Error creating booking: " + e.getMessage());
		}
	}
	
	@DeleteMapping("/deletebooking/{id}")
	public ResponseEntity<String> delete_booking(@PathVariable Long id)
	{
		try {
			bookingService.deleteBooking(id);
			return ResponseEntity.ok("Booking deleted successfully!");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Error deleting booking: " + e.getMessage());
		}
	}
}
