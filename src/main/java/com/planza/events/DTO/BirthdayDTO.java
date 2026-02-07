package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="birthdayparty")
public class BirthdayDTO {
	@Id
	private  int birthdayid;
    private String birthdaytitle ;
    private String birthdaycategory ; //cuturalwedding
    private double birthdayprice;
    private String birthdayimage ;
	public int getBirthdayid() {
		return birthdayid;
	}
	public void setBirthdayid(int birthdayid) {
		this.birthdayid = birthdayid;
	}
	public String getBirthdaytitle() {
		return birthdaytitle;
	}
	public void setBirthdaytitle(String birthdaytitle) {
		this.birthdaytitle = birthdaytitle;
	}
	public String getBirthdaycategory() {
		return birthdaycategory;
	}
	public void setBirthdaycategory(String birthdaycategory) {
		this.birthdaycategory = birthdaycategory;
	}
	public double getBirthdayprice() {
		return birthdayprice;
	}
	public void setBirthdayprice(double birthdayprice) {
		this.birthdayprice = birthdayprice;
	}
	public String getBirthdayimage() {
		return birthdayimage;
	}
	public void setBirthdayimage(String birthdayimage) {
		this.birthdayimage = birthdayimage;
	}
	public BirthdayDTO(int birthdayid, String birthdaytitle, String birthdaycategory, double birthdayprice,
			String birthdayimage) {
		super();
		this.birthdayid = birthdayid;
		this.birthdaytitle = birthdaytitle;
		this.birthdaycategory = birthdaycategory;
		this.birthdayprice = birthdayprice;
		this.birthdayimage = birthdayimage;
	}
	public BirthdayDTO() {
		super();
	}
    
    
}
