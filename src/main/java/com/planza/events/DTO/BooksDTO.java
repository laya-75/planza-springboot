package com.planza.events.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")


public class BooksDTO {
	@Id
	private  int bookid;
    private String title ;
    private String author ;
    private String category ;
    private double price;
    private String bokimage ;
    
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getBokimage() {
		return bokimage;
	}
	public void setBokimage(String bokimage) {
		this.bokimage = bokimage;
	}
	public BooksDTO(int bookid, String title, String author, String category, double price, String bokimage) {
		super();
		this.bookid = bookid;
		this.title = title;
		this.author = author;
		this.category = category;
		this.price = price;
		this.bokimage = bokimage;
	}
    
	public BooksDTO() {

		super();

	}

}
