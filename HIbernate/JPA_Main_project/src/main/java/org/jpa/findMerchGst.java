package org.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class findMerchGst {
  public static void main(String[] args) {
	  EntityManagerFactory emf=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=emf.createEntityManager();
		 
		 javax.persistence.Query q=em.createQuery("select m  from Merchent m where m.mail=?1");
		 
		 q.setParameter(1,"ram@gamil.com");
		 try {
			Merchent m=(Merchent)q.getSingleResult();
			System.out.println("found mail");
		} catch (Exception e) {
		    System.out.println("not found");
		}

}
}
