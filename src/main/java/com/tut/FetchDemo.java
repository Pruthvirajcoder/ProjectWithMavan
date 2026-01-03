package com.tut;

import com.tut.entities.Student;
import com.tut.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;


public class FetchDemo {
    public static void main(String[] args) {
        // get & load

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session=sessionFactory.openSession();

        // get student 1
        Student student=(Student)session.get(Student.class,1L);
        System.out.println(student);
        System.out.println(student.getName());

        session.close();
    }
}
