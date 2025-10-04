package com.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity

public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int b_id;
	private String bname;
	private String a_name;
	private int price;
	
	
	public Book() {
		
	}
	
	

	public Book(int b_id, String bname, String a_name, int price) {
		super();
		this.b_id = b_id;
		this.bname = bname;
		this.a_name = a_name;
		this.price = price;
	}



	public int getB_id() {
		return b_id;
	}



	public void setB_id(int b_id) {
		this.b_id = b_id;
	}



	public String getBname() {
		return bname;
	}



	public void setBname(String bname) {
		this.bname = bname;
	}



	public String getA_name() {
		return a_name;
	}



	public void setA_name(String a_name) {
		this.a_name = a_name;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
	}



	@Override
	public String toString() {
		return "Book [b_id=" + b_id + ", bname=" + bname + ", a_name=" + a_name + ", price=" + price + "]";
	}

	
}
