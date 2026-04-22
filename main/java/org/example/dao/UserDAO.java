package org.example.dao;

import org.example.Exception.ResourceNotFoundException;

import org.example.HibernateUtil;
import org.example.Entity.User;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;


public class UserDAO {

    public void save(User user) {
        Transaction transaction = null;
        try( Session session = HibernateUtil.getSessionFactory().openSession()) {
            try {
                transaction = session.beginTransaction();

                session.persist(user);

                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) {
                    transaction.rollback();
                }
                System.err.println(e.getMessage());
            }
        }catch (Exception e) {
            System.err.println(e.getMessage());

        }
    }

    public User findByID(Long id) {
        try( Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user = session.get(User.class, id);

            if(user == null) {
                throw new ResourceNotFoundException("Пользователь с id " + id + " не найдено в меню");
            }

            return  user;
        }
    }

    public User findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from User where email = :email", User.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    public List<User> findAll() {
        try( Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from User",User.class).list();
        }
    }
}
