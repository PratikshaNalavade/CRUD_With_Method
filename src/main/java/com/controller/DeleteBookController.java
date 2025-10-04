package com.controller;

import com.entities.Book;
import com.service.DeleteBookService;

public class DeleteBookController {
	
	public static void main(String[] args) {
		DeleteBookService dbs=new DeleteBookService();
		Book b=new Book();
		dbs.deleteBook(b);
	}

}
