import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jpa.Merchent;

public class UpdatedMerchant {
  public static void main(String[] args) {
	  EntityManagerFactory man=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=man.createEntityManager();
		 EntityTransaction et=em.getTransaction();
		 et.begin();
		 Merchent m=em.find(Merchent.class,1);
		 if(m!=null) {
			 m.setName("venkat");
			 et.commit();
		 }
		 else {
			 System.out.println("not found");
		 }
		}
}
