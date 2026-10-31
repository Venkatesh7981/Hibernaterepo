package org.DCL;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class saveUser {

	
	public static void main(String[] args) {
		Configuration conf=new org.hibernate.cfg.Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses=sef.openSession();
		Transaction tran=ses.getTransaction();
		tran.begin();
		User u=new User();
		u.setName("Ram");
		u.setPhone(998273273);
		u.setMail("ram@gamil.com");
		u.setPassword("ram9964");
		
		ses.save(u);
		tran.commit();
		
	}
}
