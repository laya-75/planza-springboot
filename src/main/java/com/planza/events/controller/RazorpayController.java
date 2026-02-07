package com.planza.events.controller;
import com.planza.events.service.RazorpayOrderDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.planza.events.DTO.RazorpayOrderDetailsDTO;


@RestController
@CrossOrigin(origins="*")
public class RazorpayController {

    private final RazorpayOrderDetailsService razorpayOrderDetailsService;

    RazorpayController(RazorpayOrderDetailsService razorpayOrderDetailsService) {
        this.razorpayOrderDetailsService = razorpayOrderDetailsService;
    }
	@GetMapping("/RazorPayOrder/{amount}")
	public RazorpayOrderDetailsDTO ordergenerate(@PathVariable int amount) {
		return razorpayOrderDetailsService.razorpayOrderCreation(amount);
	}
}
