package org.dcl.hibernate;

import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class FetchDeleteemp {
   
	
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter id ");
		int eid=sc.nextInt();
		 Configuration con=new Configuration();
		 con.configure();
		 SessionFactory sef=con.buildSessionFactory();
		 Session ses=sef.openSession();
		 Transaction tran=ses.getTransaction();
		   tran.begin();
		   Employee e=ses.get(Employee.class,eid);
		   if(e!=null) {
			   ses.delete(e);
			   tran.commit();
		   }
		   
		  
	}
}
