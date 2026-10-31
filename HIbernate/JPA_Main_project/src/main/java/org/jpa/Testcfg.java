package org.jpa;

import javax.persistence.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mysql.cj.Session;

public class Testcfg {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("venkat");
		System.out.println(emf);
		emf.createEntityManager();
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Merchent mt=new Merchent();
		mt.setMail("kesh@gamil.com");
		mt.setName("Kesh");
		mt.setPassword("kesh798");
//		mt.setId(101);
		mt.setPhone(9675431214L);
	em.persist(mt);
	et.commit();
	System.out.println("merchant is created successful");
	}
}
