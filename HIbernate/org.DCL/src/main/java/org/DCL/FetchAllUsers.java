package org.DCL;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchAllUsers {

	
	public static void main(String[] args) {
		Configuration conf=new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		Query<User> q=ses.createQuery("select u from User u");
		List<User> user=q.getResultList();
		if((user.size()>0)) {
			for(User u:user) {
				System.out.println(u);
			}
		}
		else {
			System.out.println("no users found");
		}
		
		
	}
}
