package com.controller;

import com.entities.Book;
import com.service.InsertBookService;

public class InsertBookController {
	
	public static void main(String[] args) {
		InsertBookService ibs=new InsertBookService();
		Book b =new Book();
		ibs.insertBook(b);
	}

}
