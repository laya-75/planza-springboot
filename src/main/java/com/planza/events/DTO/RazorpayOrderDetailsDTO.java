package com.planza.events.DTO;

public class RazorpayOrderDetailsDTO {
	private String orderid;
	private String currency;
	private int amount;
	private String key;
	public String getOrderid() {
		return orderid;
	}
	public void setOrderid(String orderid) {
		this.orderid = orderid;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public int getAmt() {
		return amount;
	}
	public void setAmt(int amount) {
		this.amount = amount;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public RazorpayOrderDetailsDTO(String orderid, String currency, int amount, String key) {
		super();
		this.orderid = orderid;
		this.currency = currency;
		this.amount = amount;
		this.key = key;
	}
	public RazorpayOrderDetailsDTO() {
		super();
	}
	
	
}
