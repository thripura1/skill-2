package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class UpdateProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, 1);

        p.setPrice(55000);

        session.update(p);

        tx.commit();
        session.close();

        System.out.println("Updated Successfully");
    }
}