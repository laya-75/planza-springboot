package com.planza.events.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bookings")
public class BookingDTO {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long eventid;
	  private String name;
	  private String email;
	  private String phone;
	  @Column(name = "event_date")
	  private int eventDate;
	  private int guests;
	  @Column(name = "eventtype")
	  private String eventtype;
	  @Column(name = "eventprice")
	  private int eventprice;
	  @Column(name = "custom_requirements")
	  private String customRequirements;
	  @Column(name = "wedding_id")
	  private int weddingId;
	  @Column(name = "payment_id")
	  private String paymentId;
	  @Column(name = "payment_status")
	  private String paymentStatus;
	  public Long getEventid() {
		  return eventid;
	  }
	  public void setEventid(Long eventid) {
		  this.eventid = eventid;
	  }
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  public String getEmail() {
		  return email;
	  }
	  public void setEmail(String email) {
		  this.email = email;
	  }
	  public String getPhone() {
		  return phone;
	  }
	  public void setPhone(String phone) {
		  this.phone = phone;
	  }
	  public int getEventDate() {
		  return eventDate;
	  }
	  public void setEventDate(int eventDate) {
		  this.eventDate = eventDate;
	  }
	  public int getGuests() {
		  return guests;
	  }
	  public void setGuests(int guests) {
		  this.guests = guests;
	  }
	  public String getEventtype() {
		  return eventtype;
	  }
	  public void setEventtype(String eventtype) {
		  this.eventtype = eventtype;
	  }
	  public int getEventprice() {
		  return eventprice;
	  }
	  public void setEventprice(int eventprice) {
		  this.eventprice = eventprice;
	  }
	  public String getCustomRequirements() {
		  return customRequirements;
	  }
	  public void setCustomRequirements(String customRequirements) {
		  this.customRequirements = customRequirements;
	  }
	  public int getWeddingId() {
		  return weddingId;
	  }
	  public void setWeddingId(int weddingId) {
		  this.weddingId = weddingId;
	  }
	  public String getPaymentId() {
		  return paymentId;
	  }
	  public void setPaymentId(String paymentId) {
		  this.paymentId = paymentId;
	  }
	  public String getPaymentStatus() {
		  return paymentStatus;
	  }
	  public void setPaymentStatus(String paymentStatus) {
		  this.paymentStatus = paymentStatus;
	  }
	  public BookingDTO(Long eventid, String name, String email, String phone, int eventDate, int guests,
			String eventtype, int eventprice, String customRequirements, int weddingId, String paymentId,
			String paymentStatus) {
		super();
		this.eventid = eventid;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.eventDate = eventDate;
		this.guests = guests;
		this.eventtype = eventtype;
		this.eventprice = eventprice;
		this.customRequirements = customRequirements;
		this.weddingId = weddingId;
		this.paymentId = paymentId;
		this.paymentStatus = paymentStatus;
	  }
	  public BookingDTO() {
		super();
	  }
	  
	  
	  
	  
	 
	  
}
