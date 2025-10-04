package com.service;

import com.dao.InsertBookDao;
import com.entities.Book;

public class InsertBookService {

	public void insertBook(Book b) {
		InsertBookDao ib=new InsertBookDao();
		ib.insertBook(b);
	}
}
