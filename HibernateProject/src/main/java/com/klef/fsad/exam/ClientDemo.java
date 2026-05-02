package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        // I. INSERT (Persistent Object)
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Invoice inv1 = new Invoice();
        inv1.setName("Laptop");
        inv1.setDescription("Electronics");
        inv1.setDate(new Date());
        inv1.setStatus("PAID");
        inv1.setAmount(50000);

        Invoice inv2 = new Invoice();
        inv2.setName("Mobile");
        inv2.setDescription("Gadget");
        inv2.setDate(new Date());
        inv2.setStatus("PENDING");
        inv2.setAmount(20000);

        session.save(inv1);
        session.save(inv2);

        tx.commit();
        session.close();

        // II. HQL (NO WHERE CLAUSE)
        Session session2 = sf.openSession();

        Query<Invoice> query = session2.createQuery("FROM Invoice", Invoice.class);
        List<Invoice> list = query.list();

        System.out.println("----- Invoice Records -----");
        for (Invoice i : list) {
            System.out.println(i.getId() + " " + i.getName() + " " +
                    i.getStatus() + " " + i.getAmount());
        }

        session2.close();
        sf.close();
    }
}