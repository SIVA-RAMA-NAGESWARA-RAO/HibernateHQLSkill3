package com.fsad.skill3;
import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.List;

public class HQLDemo {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\n--- Sort by Price ASC ---");
        Query<Product> q1 = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
        for (Product p : q1.list()) System.out.println(p);

        System.out.println("\n--- Sort by Price DESC ---");
        Query<Product> q2 = session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class);
        for (Product p : q2.list()) System.out.println(p);

        System.out.println("\n--- Sort by Quantity DESC ---");
        Query<Product> q3 = session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
        for (Product p : q3.list()) System.out.println(p);

        System.out.println("\n--- First 3 Products ---");
        Query<Product> q4 = session.createQuery("FROM Product p", Product.class);
        q4.setFirstResult(0); q4.setMaxResults(3);
        for (Product p : q4.list()) System.out.println(p);

        System.out.println("\n--- Next 3 Products ---");
        Query<Product> q5 = session.createQuery("FROM Product p", Product.class);
        q5.setFirstResult(3); q5.setMaxResults(3);
        for (Product p : q5.list()) System.out.println(p);

        System.out.println("\n--- Total Count ---");
        Long count = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class).uniqueResult();
        System.out.println("Total: " + count);

        System.out.println("\n--- Count where Quantity > 0 ---");
        Long inStock = session.createQuery("SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class).uniqueResult();
        System.out.println("In Stock: " + inStock);

        System.out.println("\n--- Min & Max Price ---");
        Object[] minMax = session.createQuery("SELECT MIN(p.price), MAX(p.price) FROM Product p", Object[].class).uniqueResult();
        System.out.println("Min: " + minMax[0] + " Max: " + minMax[1]);

        System.out.println("\n--- Group by Description ---");
        Query<Object[]> q9 = session.createQuery("SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description", Object[].class);
        for (Object[] row : q9.list()) System.out.println(row[0] + " : " + row[1]);

        System.out.println("\n--- Price Between 500 and 5000 ---");
        Query<Product> q10 = session.createQuery("FROM Product p WHERE p.price BETWEEN :min AND :max", Product.class);
        q10.setParameter("min", 500.0); q10.setParameter("max", 5000.0);
        for (Product p : q10.list()) System.out.println(p);

        System.out.println("\n--- Name starts with L ---");
        Query<Product> q11 = session.createQuery("FROM Product p WHERE p.productName LIKE :pattern", Product.class);
        q11.setParameter("pattern", "L%");
        for (Product p : q11.list()) System.out.println(p);

        System.out.println("\n--- Name ends with r ---");
        Query<Product> q12 = session.createQuery("FROM Product p WHERE p.productName LIKE :pattern", Product.class);
        q12.setParameter("pattern", "%r");
        for (Product p : q12.list()) System.out.println(p);

        System.out.println("\n--- Name contains o ---");
        Query<Product> q13 = session.createQuery("FROM Product p WHERE p.productName LIKE :pattern", Product.class);
        q13.setParameter("pattern", "%o%");
        for (Product p : q13.list()) System.out.println(p);

        session.close();
        System.out.println("\nAll HQL Queries Done!");
    }
}