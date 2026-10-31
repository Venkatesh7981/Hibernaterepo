package org.dcl.hibernate;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Test {

    public static void main(String[] args) {

        Configuration conf = new Configuration();
        conf.configure(); // Load Hibernate configuration
        SessionFactory sef = conf.buildSessionFactory();

        System.out.println(sef);

    }
}
