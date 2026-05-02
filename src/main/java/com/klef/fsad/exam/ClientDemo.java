package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Booking b1 = new Booking("Nishi", new Date(), "CONFIRMED", 2500);
        Booking b2 = new Booking("Priya", new Date(), "PENDING", 1800);

        session.save(b1);
        session.save(b2);

        tx.commit();

        session.beginTransaction();

        Query<Booking> query = session.createQuery("from Booking", Booking.class);
        List<Booking> list = query.list();

        System.out.println("---- Booking Records ----");

        for (Booking b : list) 
        {
            System.out.println(
                b.getId() + " | " +
                b.getName() + " | " +
                b.getDate() + " | " +
                b.getStatus() + " | " +
                b.getAmount()
            );
        }

        session.getTransaction().commit();
        session.close();
    }
}