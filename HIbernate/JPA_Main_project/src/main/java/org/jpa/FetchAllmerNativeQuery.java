package org.jpa;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class FetchAllmerNativeQuery {

	
	public static void main(String[] args) {
		
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("venkat");
		EntityManager em=fac.createEntityManager();
		Query q=em.createNativeQuery("select * from Merchent",Merchent.class);// if you no write merchent.class the u get he exception ccle
		List<Merchent> m=q.getResultList();
		
		if(m.size()>0) {
			
			for(Merchent me:m) {
				System.out.println(me);
			}
			
		}
		else {
			System.out.println("not found");
		}
	}
}
