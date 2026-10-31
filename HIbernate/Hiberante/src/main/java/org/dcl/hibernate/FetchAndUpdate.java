package org.dcl.hibernate;

import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchAndUpdate {
  
	
 public static void main(String[] args) {
		 
		 Configuration con=new Configuration();
		 con.configure();
		 SessionFactory sef=con.buildSessionFactory();
		 Session ses=sef.openSession();
		 Transaction tran=ses.getTransaction();
		Employee e=ses.get(Employee.class, 1);
		 if(e!=null) {
			 e.setName("Venkat");
			 e.setDesg("engineer");
			 e.setPhoneno(7982177);
			 e.setEmail("e34id@gamil.com");
			 tran.commit();
		 }
		 else {
			 
		 }
 
   }
		 
}
