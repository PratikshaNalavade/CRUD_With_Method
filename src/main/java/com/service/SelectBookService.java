package com.service;

import com.dao.SelectBookDao;
import com.entities.Book;

public class SelectBookService {
	
	public void selectBook(Book b) {
		SelectBookDao sb=new SelectBookDao();
		sb.selectBook(b);
	}

}
