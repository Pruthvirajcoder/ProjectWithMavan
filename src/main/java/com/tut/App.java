package com.tut;

import com.tut.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tut.util.HibernateUtil;
import org.hibernate.Transaction;

import java.util.Date;

public class App
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        System.out.println("we are going to learn hibernate [ORM Tool]");

        Student student=new Student();
        student.setName("raj pawar");
        student.setActive(true);
        student.setAbout("ydbd hd  ud jd cjd chcchc chdbd");
        student.setCollege("symbiosis");
        student.setFatherName("prataprao");
        student.setPhone("7666595050");

        Student student1=new Student();
        student1.setName("jay pawar");
        student1.setActive(true);
        student1.setAbout("ydbd hd  ud  urb jd cjd chcchc chdbd");
        student1.setCollege("jspm");
        student1.setFatherName("prataprao");
        student1.setPhone("7666595051");

        Student student2=new Student();
        student2.setName("yash pawar");
        student2.setActive(true);
        student2.setAbout("ydbd hd fjgj  ud jd cjd chcchc chdbd");
        student2.setCollege("Dhk");
        student2.setFatherName("nanaso");
        student2.setPhone("7666595052");

        // creating object of address class
        Address ad=new Address();
        ad.setStreet("street1");
        ad.setCity("Pune");
        ad.setOpen(true);
        ad.setAddedDate(new Date());
        ad.setX(123.321);


        SessionFactory sessionFactory =HibernateUtil.getSessionFactory();
        System.out.println(sessionFactory);

        Session session=sessionFactory.openSession();
        Transaction transaction=null;

        try{
            transaction=session.beginTransaction();
            session.persist(student1);
            session.persist(student);
            session.persist(student2);
            session.persist(ad);
            transaction.commit();
            System.out.println("student created sussesfuly");

        } catch (Exception e) {
            if (transaction !=null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
        finally {
            session.close();
        }
    }
}
