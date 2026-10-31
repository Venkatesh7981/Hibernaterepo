package org.dcl.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class getResultListHql {
 
	 public static void main(String[] args) {
		 
		Configuration conf=new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		
		 Query<Employee> q=ses.createQuery("select e from Employee e");
		 List<Employee> rl = q.getResultList(); //control 1 select first return type we will get
		if(rl.size()>0) {
			for(Employee emp:rl) {
				System.out.println(emp);
			}
		}
		
	}
}
