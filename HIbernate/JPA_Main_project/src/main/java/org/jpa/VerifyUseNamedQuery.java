package org.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class VerifyUseNamedQuery {

	
	public static void main(String[] args) {
		
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("venkat");
		EntityManager em=fac.createEntityManager();
		Query q=em.createNamedQuery("verifyemail");
		q.setParameter(1,"ram@gamil.com");
		try {
			
			Merchent s= (Merchent) q.getSingleResult();
			System.out.println(s);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
