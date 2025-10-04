package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Book;

public class UpdateBookDao {
	
	public void updateBook(Book b) {
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Book.class);
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		int id=2;
		Book b1=ss.get(Book.class, id );
		b1.setBname("The Hobbit	");
		
		ss.merge(b1);
		
		System.out.println("Data is updated");
		tr.commit();
		ss.close();
	}

}
