package org.dcl.hibernate;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class FetchEmplGet {
  public static void main(String[] args) {
	 
	 Configuration con=new Configuration();
	 con.configure();
	 SessionFactory sef=con.buildSessionFactory();
	 Session ses=sef.openSession();
	 Employee e=ses.get(Employee.class, 1);
	 if(e!=null) {
		 System.out.println(e);
	 }
	 else {
		 System.out.println("not found");
	 }
}
}
