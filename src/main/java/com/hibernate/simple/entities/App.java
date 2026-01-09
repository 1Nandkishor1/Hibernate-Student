package com.hibernate.simple.entities;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.hibernate.simple.entities.Student;

public class App {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        
        Student st = new Student(301, "Vishal", "Delhi");
        
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        session.save(st);
        
        tx.commit();
        session.close();
        factory.close();
        System.out.println("Single Student App: Data Saved!");
    }
}