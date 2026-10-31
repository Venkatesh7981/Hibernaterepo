
package org.jpa;

import javax.persistence.*;
import java.util.List;

public class FinadallNamesMer {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("venkat");

        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery(
                "SELECT m.name FROM Merchent m"
        );

        try {
           

            List<String> names = q.getResultList();

            for (String name : names) {
                System.out.println(name);
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}