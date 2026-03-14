package com.fsad.skill3;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProductData {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Mouse", 500, 20, "Electronics"));
        session.save(new Product("Keyboard", 700, 15, "Electronics"));
        session.save(new Product("Laptop", 55000, 5, "Computer"));
        session.save(new Product("Chair", 1500, 10, "Furniture"));
        session.save(new Product("Table", 3000, 7, "Furniture"));
        session.save(new Product("Monitor", 8000, 8, "Electronics"));
        session.save(new Product("Pen", 20, 100, "Stationery"));
        session.save(new Product("Notebook", 50, 60, "Stationery"));

        tx.commit();
        session.close();
        System.out.println("Data Inserted!");
    }
}