package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Book;


import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class SelectBookDao {
	
	public void selectBook(Book b) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Book.class );
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		CriteriaBuilder hcb = ss.getCriteriaBuilder();
		CriteriaQuery<Object> cb = hcb.createQuery();
		Root<Book> root = cb.from(Book.class);
		cb.select(root);
		
		cb.select(root);
		
		Query query=ss.createQuery(cb);
		List<Book> list = query.getResultList();
		for (Book book : list) {
			System.out.println(book);
		}
	}

}
