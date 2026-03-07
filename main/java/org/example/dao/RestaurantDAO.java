package org.example.dao;

import org.example.Dish;
import org.example.Exception.ResourceNotFoundException;
import org.example.HibernateUtil;
import org.example.Restaurant;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RestaurantDAO {
    public void save(Restaurant restaurant) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.persist(restaurant);

            transaction.commit();
        }
        catch(Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            System.err.println(e.getMessage());
        }
    }

    public List<Restaurant> findAll() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Restaurant", Restaurant.class).list();
        }
    }

    public Restaurant findById(Long id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Restaurant restaurant = session.get(Restaurant.class, id);

            if(restaurant == null) {
                throw new ResourceNotFoundException("Ресторан с id " + id + " не найдено в меню");
            }

            return restaurant;
        }
    }
}
