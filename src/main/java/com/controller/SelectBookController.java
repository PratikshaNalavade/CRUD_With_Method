package com.controller;

import com.entities.Book;
import com.service.SelectBookService;

public class SelectBookController {
	
	public static void main(String[] args) {
		SelectBookService sbs=new SelectBookService();
		Book b=new Book();
		sbs.selectBook(b);
	}

}
