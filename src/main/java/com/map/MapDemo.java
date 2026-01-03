package com.map;

import com.tut.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class MapDemo {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        // Question 1
        Quation q1 = new Quation();
        q1.setQuationId(101);
        q1.setQuation("what is java");

        Answer a1 = new Answer();
        a1.setAnswerId(201);
        a1.setAnswer("java is a programming language");

        q1.setAnswer(a1); // Link Answer to Question

        // Question 2
        Quation q2 = new Quation();
        q2.setQuationId(102);
        q2.setQuation("what is python");

        Answer a2 = new Answer();
        a2.setAnswerId(202);
        a2.setAnswer("python is also a programming language");

        q2.setAnswer(a2);

        // Persist both
        session.persist(q1);
        session.persist(q2);
        session.persist(a1);
        session.persist(a2);

        transaction.commit();
        System.out.println("Tables mapped successfully");

        session.close();
        sessionFactory.close();
    }
}
