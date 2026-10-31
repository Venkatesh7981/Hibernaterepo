import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.jpa.Merchent;

public class FindMerchById {

	 public static void main(String[] args) {
		
		 EntityManagerFactory man=Persistence.createEntityManagerFactory("venkat");
		 EntityManager em=man.createEntityManager();
		 Merchent m=em.find(Merchent.class, 1);
		 if(m!=null) {
			 System.out.println(m);
		 }
		 else {
			 System.out.println("not found");
		 }
		 
	}
}
