package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name= "corporateevents")

public class ProductsDTO {
	
	@Id
private int corporateid;
private String corporatetitle;
private String corporatecategory;
private int corporateprice;
private String corporateimage;
public int getCorporateid() {
	return corporateid;
}
public void setCorporateid(int corporateid) {
	this.corporateid = corporateid;
}
public String getCorporatetitle() {
	return corporatetitle;
}
public void setCorporatetitle(String corporatetitle) {
	this.corporatetitle = corporatetitle;
}
public String getCorporatecategory() {
	return corporatecategory;
}
public void setCorporatecategory(String corporatecategory) {
	this.corporatecategory = corporatecategory;
}
public int getCorporateprice() {
	return corporateprice;
}
public void setCorporateprice(int corporateprice) {
	this.corporateprice = corporateprice;
}
public String getCorporateimage() {
	return corporateimage;
}
public void setCorporateimage(String corporateimage) {
	this.corporateimage = corporateimage;
}
public ProductsDTO(int corporateid, String corporatetitle, String corporatecategory, int corporateprice,
		String corporateimage) {
	super();
	this.corporateid = corporateid;
	this.corporatetitle = corporatetitle;
	this.corporatecategory = corporatecategory;
	this.corporateprice = corporateprice;
	this.corporateimage = corporateimage;
}
public ProductsDTO() {
	super();
}




}
