package org.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import org.hibernate.query.Query;

public class Verifymerphonandpass {
  public static void main(String[] args) {
	
	  EntityManagerFactory emf=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=emf.createEntityManager();
		 Query q=(Query) em.createQuery("select m from Merchent m where m.phone=?1 and m.password=?2");
		 
		 q.setParameter(1,9675431214L);
		 q.setParameter(2,"kesh798");
		 try {
		 Merchent m=(Merchent)q.getSingleResult();
		 System.out.println("merchant found ");
		 }
		 catch(NoResultException e) {
			 System.out.println("No user found ");
		 }
}
}
