package com.mainclass;

import org.hibernate.Session;


import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.entity.EmployeeData;


public class InsertData {

	public static void main(String[] args) {
		Configuration cfg= new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(EmployeeData.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session ss=sf.openSession();
		Transaction tr=ss.beginTransaction();
		
		String hqlQuery = "insert into EmployeeData(ename,salary,address, phone)values(:ename,:salary,:address,:phone)";
		MutationQuery query = ss.createNativeMutationQuery(hqlQuery);
		
		query.setParameter("ename", "Avishkar");
		query.setParameter("salary", 35000);
		query.setParameter("address", "Beed");
		query.setParameter("phone", 986547676);
		query.executeUpdate();

		System.out.println("Data is inserted...");
		tr.commit();
		ss.close();
		
		
		

	}

}
