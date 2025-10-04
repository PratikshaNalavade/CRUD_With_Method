package com.service;

import com.dao.DeleteBookDao;
import com.entities.Book;

public class DeleteBookService {
	
	public void deleteBook(Book b) {
		DeleteBookDao db=new DeleteBookDao();
		db.deleteBook(b);
	}

}
