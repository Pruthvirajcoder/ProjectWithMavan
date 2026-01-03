package com.tut.util;
import com.tut.entities.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


        public class HibernateUtil {
            private static SessionFactory sessionFactory;

            static {
                try {
                    if (sessionFactory == null) {
                        sessionFactory = new Configuration()
                                .configure("hibernate.cfg.xml")
                                //.addAnnotatedClass(Student.class)
                                .buildSessionFactory();
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Failed to initialize Hibernate SessionFactory", e);
                }
    }
    public static SessionFactory getSessionFactory(){
                return sessionFactory;
    }

}
