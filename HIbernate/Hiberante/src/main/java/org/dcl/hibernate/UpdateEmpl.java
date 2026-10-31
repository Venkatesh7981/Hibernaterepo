package org.dcl.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEmpl {
public static void main(String[] args) {
	
	 Configuration con=new Configuration();
	 con.configure();
	 SessionFactory sef=con.buildSessionFactory();
	 Session ses=sef.openSession();
	 Transaction tran=ses.getTransaction();
	   tran.begin();
	   Employee e=new Employee();
	   e.setId(1);
	   e.setName("Venkat");
	   e.setDesg("Software");
	   e.setPhoneno(7983723);
	   e.setSalary(41000);
	   e.setEmail("vkuruc@31.com");
	   e.setPassword("venka78");
	   ses.update(e);
	   tran.commit();
	
    }
}
