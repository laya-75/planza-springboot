package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="eventdecor")
public class DecorDTO {
	@Id
	private int decorid;
	private String decortitle;
	private String decorcategory;
	private int decorprice;
	private String decorimage;
	public int getDecorid() {
		return decorid;
	}
	public void setDecorid(int decorid) {
		this.decorid = decorid;
	}
	public String getDecortitle() {
		return decortitle;
	}
	public void setDecortitle(String decortitle) {
		this.decortitle = decortitle;
	}
	public String getDecorcategory() {
		return decorcategory;
	}
	public void setDecorcategory(String decorcategory) {
		this.decorcategory = decorcategory;
	}
	public int getDecorprice() {
		return decorprice;
	}
	public void setDecorprice(int decorprice) {
		this.decorprice = decorprice;
	}
	public String getDecorimage() {
		return decorimage;
	}
	public void setDecorimage(String decorimage) {
		this.decorimage = decorimage;
	}
	public DecorDTO(int decorid, String decortitle, String decorcategory, int decorprice, String decorimage) {
		super();
		this.decorid = decorid;
		this.decortitle = decortitle;
		this.decorcategory = decorcategory;
		this.decorprice = decorprice;
		this.decorimage = decorimage;
	}
	public DecorDTO() {
		super();
	}
	
	
}
