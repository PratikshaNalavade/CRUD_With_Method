package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Book;

public class InsertBookDao {
	
	public void insertBook(Book b) {
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Book.class);
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		Book b1=new Book();
		b.setA_name("George R.R. Martin");
		b.setBname("A Game of Thrones");
		b.setPrice(1500);
		
		ss.persist(b);
		ss.close();
		
	}
	

}
