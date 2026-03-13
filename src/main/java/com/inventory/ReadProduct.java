package com.inventory;

import org.hibernate.Session;

public class ReadProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = session.get(Product.class, 1);

        System.out.println("ID: " + p.getId());
        System.out.println("Name: " + p.getName());
        System.out.println("Price: " + p.getPrice());

        session.close();
    }
}