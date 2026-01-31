package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // 1. Sort by price ASC
        Query<Product> q1 =
            session.createQuery("from Product order by price asc", Product.class);
        q1.list().forEach(p ->
            System.out.println(p.getName() + " " + p.getPrice()));

        // 2. Sort by price DESC
        Query<Product> q2 =
            session.createQuery("from Product order by price desc", Product.class);
        q2.list().forEach(p ->
            System.out.println(p.getName() + " " + p.getPrice()));

        // 3. Sort by quantity DESC
        Query<Product> q3 =
            session.createQuery("from Product order by quantity desc", Product.class);
        q3.list().forEach(p ->
            System.out.println(p.getName() + " " + p.getQuantity()));

        // 4. Pagination – first 3
        Query<Product> q4 =
            session.createQuery("from Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        q4.list().forEach(p -> System.out.println(p.getName()));

        // 5. Pagination – next 3
        Query<Product> q5 =
            session.createQuery("from Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        q5.list().forEach(p -> System.out.println(p.getName()));

        // 6. Aggregate – count
        Long count = session.createQuery(
            "select count(p) from Product p", Long.class).uniqueResult();
        System.out.println("Total products: " + count);

        // 7. Min & Max price
        Object[] minMax = session.createQuery(
            "select min(price), max(price) from Product",
            Object[].class).uniqueResult();
        System.out.println("Min: " + minMax[0]);
        System.out.println("Max: " + minMax[1]);

        // 8. WHERE – price range
        session.createQuery(
            "from Product where price between 1000 and 10000",
            Product.class).list()
            .forEach(p -> System.out.println(p.getName()));

        // 9. LIKE examples
        session.createQuery(
            "from Product where name like 'M%'",
            Product.class).list()
            .forEach(p -> System.out.println(p.getName()));

        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
