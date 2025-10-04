package com.mainclass;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import com.entity.EmployeeData;


public class FetchAllRecord {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(EmployeeData.class );
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
					
		String hqlQuery="from EmployeeData";
//		Query query=ss.createQuery(hqlQuery, Student.class);
//		List<Student> list=query.getResultList();
		
		Query<EmployeeData> query = ss.createQuery(hqlQuery, EmployeeData.class);
		List<EmployeeData> list = query.list();
		
		for (EmployeeData employeeData : list) {
			System.out.println(employeeData);
			
		}
		

	}

}
