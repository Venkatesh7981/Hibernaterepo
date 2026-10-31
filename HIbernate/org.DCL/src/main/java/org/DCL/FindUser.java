package org.DCL;

import org.hibernate.*;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
public class FindUser {

	
	Scanner sc=new Scanner(System.in);
   	
	
	public static void main(String[] args) {
		Configuration conf=new org.hibernate.cfg.Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		User u=ses.get(User.class,1);
		if(u!=null) {
			System.out.println(u);
		}
		else {
			System.out.println("not found");
		}
	}
}
