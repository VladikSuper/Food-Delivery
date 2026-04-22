package org.example;

import lombok.Getter;

import org.example.Entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    @Getter
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure()
                    .addAnnotatedClass(User.class)
                    .addAnnotatedClass(Order.class)
                    .addAnnotatedClass(Restaurant.class)
                    .addAnnotatedClass(Dish.class)
                    .addAnnotatedClass(OrderItem.class)
                    .buildSessionFactory();
        }
        catch (Exception e) {
            System.err.println(e.getMessage());
            throw e;
        }
    }

    public static void shutdown() {
        sessionFactory.close();
    }
}
