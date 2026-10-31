package org.jpa;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.hibernate.query.Query;

public class getAllMer {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=emf.createEntityManager();
		 
		 javax.persistence.Query q=em.createQuery("select m  from Merchent m");
		 
		List<Merchent> li=q.getResultList();
		if(li.size()>0) {
			for(Merchent m:li) {
				System.out.println(m);
			}
			
		}
		else {
			System.out.println("not found");
		}
	}
}