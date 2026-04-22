package org.example.dao;

import org.example.Entity.Dish;
import org.example.Exception.ResourceNotFoundException;
import org.example.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DishDAO {
    public void save(Dish dish) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.persist(dish);

            transaction.commit();
        }
        catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println(e.getMessage());
        }
    }

    public List<Dish> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Dish", Dish.class).list();
        }
    }

    public List<Dish> findAllDishInRestaurant(Long restaurantID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Dish d where d.restaurant.id = :restaurantID", Dish.class)
                    .setParameter("restaurantID", restaurantID).list();
        }
    }

    public Dish findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Dish dish = session.get(Dish.class, id);

            if(dish == null) {
                throw new ResourceNotFoundException("Блюдо с id " + id + " не найдено в меню");
            }

            return dish;
        }
    }
}
