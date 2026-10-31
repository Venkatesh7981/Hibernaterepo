package org.jpa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdatebyUsingMerge {

	 public static void main(String[] args) {
		 EntityManagerFactory man=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=man.createEntityManager();
		 EntityTransaction et=em.getTransaction();
		 et.begin();
		 
		 Merchent m=new Merchent();
		 m.setPassword("7981");
		 m.setMail("krish@mail.com");
		 em.merge(m);//lly save or persisitence method jd
		 et.commit();
	}
}
