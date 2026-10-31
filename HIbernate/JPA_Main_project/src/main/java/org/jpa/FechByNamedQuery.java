package org.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.*;

public class FechByNamedQuery {

	
	public static void main(String[] args) {
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("venkat");
		EntityManager em=fac.createEntityManager();
		Query q=em.createNamedQuery("fetchall");
		List<Merchent> lm=q.getResultList();
		if(lm.size()>0) {
			for(Merchent me:lm) {
				System.out.println(me);
			}
		}
		else {
			System.out.println("no found");
		}
				
	}
}
