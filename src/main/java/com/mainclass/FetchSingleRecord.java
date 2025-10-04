package com.mainclass;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import com.entity.EmployeeData;


public class FetchSingleRecord {

	public static void main(String[] args) {
		Configuration cfg= new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(EmployeeData.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session ss=  sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		String hqlQuery = "from EmployeeData where e_id =: id";
		Query<EmployeeData> query = ss.createQuery(hqlQuery);
		query.setParameter("id", 2);

		EmployeeData s = query.getSingleResult();
		System.out.println(s);

//		System.out.println("Data is deleted...");
		tr.commit();
		ss.close();


	}

}
