package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Book;

public class DeleteBookDao {
	
	public void deleteBook(Book b) {
	
	Configuration cfg=new Configuration();
	cfg.configure();
	cfg.addAnnotatedClass(Book.class);
	
	SessionFactory sf= cfg.buildSessionFactory();
	Session ss= sf.openSession();
	Transaction tr= ss.beginTransaction();
	
	
	int id=3;
	Book b1=ss.get(Book.class, id);
	
	System.out.println("Data is deleted");
	
	ss.remove(b1);
	tr.commit();
	ss.close();
	}
}
