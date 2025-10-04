package com.mainclass;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import com.entity.EmployeeData;


public class UpdateData {

	public static void main(String[] args) {
		Configuration cfg= new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(EmployeeData.class);
		
		SessionFactory sf= cfg.buildSessionFactory();
		Session ss= sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		String hqlQuery = "update EmployeeData set ename=:myname, address=:address where e_id=:id";

		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("myname", "rahul");
		query.setParameter("address", "nashik");
		
		
		query.setParameter("id", 2);
		query.executeUpdate();

		System.out.println("Data is updated...");
		tr.commit();
		ss.close();
		
	}

}
