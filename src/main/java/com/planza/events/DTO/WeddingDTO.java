package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="wedcategory")
public class WeddingDTO {
	@Id
	private  int weddingid;
    private String weddingtitle ;
    private String weddingcategory ; //cuturalwedding
    private double weddingprice;
    private String weddingimage ;
    
	public int getWeddingid() {
		return weddingid;
	}
	public void setWeddingid(int weddingid) {
		this.weddingid = weddingid;
	}
	public String getWeddingtitle() {
		return weddingtitle;
	}
	public void setWeddingtitle(String weddingtitle) {
		this.weddingtitle = weddingtitle;
	}
	public String getWeddingcategory() {
		return weddingcategory;
	}
	public void setWeddingcategory(String weddingcategory) {
		this.weddingcategory = weddingcategory;
	}
	public double getWeddingprice() {
		return weddingprice;
	}
	public void setWeddingprice(double weddingprice) {
		this.weddingprice = weddingprice;
	}
	public String getWeddingimage() {
		return weddingimage;
	}
	public void setWeddingimage(String weddingimage) {
		this.weddingimage = weddingimage;
	}
	public WeddingDTO(int weddingid, String weddingtitle, String weddingcategory, double weddingprice,
			String weddingimage) {
		super();
		this.weddingid = weddingid;
		this.weddingtitle = weddingtitle;
		this.weddingcategory = weddingcategory;
		this.weddingprice = weddingprice;
		this.weddingimage = weddingimage;
	}
    
	public WeddingDTO() {

		super();

	}

}
