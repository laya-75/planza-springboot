package com.planza.events.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "user_registration_details")
public class UserRegistration {
	@Column
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int userid;
	
	@Column(nullable =false)
	private String username;
	
	@Column(nullable =false)
	private String useremail;
	
	@Column(nullable =false)
	private String userpassword;
	
	@Column
	private int usertype;
	
	//default constructor
	public UserRegistration() {
		super();
	}
	
	//setters and getters
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getUserpassword() {
		return userpassword;
	}
	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}
	public int getUsertype() {
		return usertype;
	}
	public void setUsertype(int usertype) {
		this.usertype = usertype;
	}
	
	
	
}
