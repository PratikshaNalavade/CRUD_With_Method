package com.service;

import com.dao.UpdateBookDao;
import com.entities.Book;

public class UpdateBookService {
	
	public void updateBook(Book b) 
	{
		UpdateBookDao ub=new UpdateBookDao();
		ub.updateBook(b);
	}

}
