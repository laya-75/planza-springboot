package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_registration_details")
public class LoginDTO {
	@Id
	private int userid;
	private String useremail;
    private String password;
	public LoginDTO(int userid, String useremail, String password) {
		super();
		this.userid = userid;
		this.useremail = useremail;
		this.password = password;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUseremail() {
		return useremail;
	}
	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public LoginDTO() {
		super();
	}

    
}
