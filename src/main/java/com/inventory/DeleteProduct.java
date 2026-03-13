package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class DeleteProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, 2);

        session.delete(p);

        tx.commit();
        session.close();

        System.out.println("Deleted Successfully");
    }
}