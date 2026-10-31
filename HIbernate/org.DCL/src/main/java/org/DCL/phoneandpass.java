package org.DCL;

import javax.persistence.NoResultException;
import org.hibernate.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class phoneandpass {

	public static void main(String[] args) {
		Configuration conf=new org.hibernate.cfg.Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		Query<User> q=ses.createQuery("select u from User u where u.mail=?1 and u.password=?2");
		q.setParameter(1,"venk@gamil.com");
		q.setParameter(2,"798171ayau");
		try {
			User emPass=q.getSingleResult();
			System.out.println(emPass);
		}
		catch(NoResultException e) {
			e.printStackTrace();
		}
		
	}
}
