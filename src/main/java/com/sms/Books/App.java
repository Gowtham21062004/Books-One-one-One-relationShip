package com.sms.Books;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner Sc = new Scanner(System.in);
    	
    	System.out.println("Enter name,price,noOfPages");
    	Book book = new Book(Sc.next(),Sc.nextInt(),Sc.nextInt());
    	
    	System.out.println("Enter the name of author, gender,age,address");
    	Author author = new Author(Sc.next(),Sc.next(),Sc.nextInt(),Sc.next());
    	
    	book.setAuthor(author);
    	
    SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    Session session = sessionFactory.openSession();
    Transaction transaction = session.beginTransaction();
    
    session.persist(book);
    
    transaction.commit();
    session.close();
    sessionFactory.close();
    Sc.close();
        System.out.println("Hello World!");
    }
}
