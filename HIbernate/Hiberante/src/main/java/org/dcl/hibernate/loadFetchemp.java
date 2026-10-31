package org.dcl.hibernate;


import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class loadFetchemp {

	
	 public static void main(String[] args) {
		 
		 Configuration con=new Configuration();
		 con.configure();
		 SessionFactory sef=con.buildSessionFactory();
		 Session ses=sef.openSession();
		 try {
			 Employee e=ses.load(Employee.class, 3);
			 
      		 System.out.println(e);
		 }
		 catch(ObjectNotFoundException e) {
			 System.out.println("employee info not found since id invalid ");
		 }
		 
		 
	}
}
