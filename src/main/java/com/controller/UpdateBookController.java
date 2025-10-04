package com.controller;

import com.entities.Book;
import com.service.UpdateBookService;

public class UpdateBookController {
	
	public static void main(String[] args) {
		UpdateBookService ubs=new UpdateBookService();
		Book b1=new Book();
		ubs.updateBook(b1);
	}

}
