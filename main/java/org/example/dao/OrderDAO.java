package org.example.dao;

import org.example.Exception.ResourceNotFoundException;
import org.example.HibernateUtil;
import org.example.Entity.Order;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class OrderDAO {

    public void save(Order order) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(order);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Order findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Order order = session.get(Order.class, id);

            if(order == null) {
                throw new ResourceNotFoundException("Заказ с id " + id + " не найдено в меню");
            }

            return order;
        }
    }

    public List<Order> findByUserId(Long userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT DISTINCT o from Order o JOIN FETCH o.items i JOIN FETCH i.dish where o.user.id = :userId", Order.class)
                    .setParameter("userId", userId)
                    .list();
        }
    }
}