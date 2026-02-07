package com.planza.events.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.RazorpayOrderDetailsDTO;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class RazorpayOrderDetailsService {
	@Value("${razorpay.key}")
	private String KEY;
	
	@Value("${razorpay.secret}")
	private String KEY_SECRET;
	
	@Value("${razorpay.currency}")
	private String CURRENCY;
	
	public RazorpayOrderDetailsDTO razorpayOrderCreation(int amount) {
		
		try { JSONObject jsonobject = new JSONObject();
				jsonobject.put("amount", amount*100);
				jsonobject.put("currency", CURRENCY);		
				RazorpayClient razorpayclient = new RazorpayClient(KEY, KEY_SECRET);
				
				Order order = razorpayclient.orders.create(jsonobject);		
				
				RazorpayOrderDetailsDTO razorpaydetails = new RazorpayOrderDetailsDTO
						(order.get("id"),
						 order.get("currency"),
						 order.get("amount"),
						 KEY);
				return razorpaydetails;
		}
		catch(Exception e) {
			System.out.println(e.toString());
			return null;
		}
		
	}
	
	
}
		
	
	
