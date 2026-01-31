package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class InsertProducts {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 55000, 10));
        session.save(new Product("Mouse", "Electronics", 800, 50));
        session.save(new Product("Keyboard", "Electronics", 1200, 30));
        session.save(new Product("Monitor", "Electronics", 15000, 15));
        session.save(new Product("Printer", "Office", 9000, 5));
        session.save(new Product("Speaker", "Audio", 3000, 0));

        tx.commit();
        session.close();

        System.out.println("Products inserted for Skill-3");
    }
}
