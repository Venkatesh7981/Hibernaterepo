package org.DCL;

import javax.persistence.NoResultException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchEmailbyUser {

	  public static void main(String[] args) {
		  Configuration conf=new Configuration();
			conf.configure();
			SessionFactory sef=conf.buildSessionFactory();
			Session ses=sef.openSession();
			Query<User> q=ses.createQuery("select u from User u where u.mail=?1");
			q.setParameter(1,"venk@gamil.com");
			 try {
				 User sr = q.getSingleResult();
				 System.out.println("User Info");
			 }
			 catch(NoResultException e){
				 
				 System.out.println("User is not verfied");
			 }
	}
}
