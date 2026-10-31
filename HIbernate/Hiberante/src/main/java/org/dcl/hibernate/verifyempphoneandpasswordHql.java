package org.dcl.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


import java.util.*;

import javax.persistence.NoResultException;

public class verifyempphoneandpasswordHql {
  
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the phno");
		long phno=sc.nextInt();
		System.out.println("enter the password");
		String pass=sc.next();
		Configuration conf=new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		
		 Query<Employee> q=ses.createQuery("select e from Employee e where e.phoneno=?1 and e.password=?2");
		 q.setParameter(1, phno);
		 q.setParameter(2,pass );
		 try {
			 Employee sr = q.getSingleResult();
			 System.out.println("employee info");
		 }
		 catch(NoResultException e){
			 
			 System.out.println("employee is not verfied");
		 }
		 
		 
	}
}
