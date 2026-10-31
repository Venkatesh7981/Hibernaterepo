
package org.jpa;
import javax.persistence.*;
import java.util.List;
class AllMailId{






    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("venkat");

        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery(
                "SELECT m.mail FROM Merchent m"
        );

        try {
           

            List<String> mails = q.getResultList();

            for (String name : mails) {
                System.out.println(name);
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}