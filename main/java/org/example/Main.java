package org.example;

import org.example.Entity.Dish;
import org.example.Entity.Restaurant;
import org.example.Entity.User;
import org.example.dao.*;
import org.example.Service.OrderService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();
        RestaurantDAO restaurantDAO = new RestaurantDAO();
        OrderService orderService = new OrderService();
        DishDAO dishDAO = new DishDAO();
        OrderDAO orderDAO = new OrderDAO();


        try {
            User user = User.builder()
                    .name("Rita")
                    .email("Rita@example.com")
                    .address("Gagarina 17")
                    .build();
            userDAO.save(user);
            System.out.println("Пользователь сохранен с ID: " + user.getId());

            Restaurant rest = Restaurant.builder()
                    .name("Mak.by")
                    .menu( new ArrayList<Dish>())
                    .build();

            Dish dish1 = Dish.builder()
                    .name("Whopper Mak.by")
                    .price(15.0)
                    .restaurant(rest)
                    .build();
            Dish dish2 = Dish.builder()
                    .name("Fries Mak.by")
                    .price(5.0)
                    .restaurant(rest)
                    .build();

            rest.getMenu().add(dish1);
            rest.getMenu().add(dish2);

            restaurantDAO.save(rest);
            System.out.println("Ресторан и меню сохранены, ID: " + rest.getId());

            Long whopperId = dishDAO.findAll().get(0).getId();
            Long friesId = dishDAO.findAll().get(1).getId();

            Map<Long, Integer> basket = new HashMap<>();
            basket.put(whopperId, 2); // 2 Вопер Mak.by
            basket.put(friesId, 1);   // 1 Картошка Mak.by

            orderService.createOrder(user.getId(), rest.getId(), basket);
            System.out.println("Заказ успешно оформлен!");

            System.out.println("Заказ: ");
            orderDAO.findByUserId(user.getId()).forEach(order -> {
                System.out.println("Заказ #" + order.getId() + " Статус: " + order.getStatus());
                System.out.println("Итоговая сумма: " + order.getTotalPrice());
                order.getItems().forEach(item ->
                        System.out.println("- " + item.getDish().getName() + " x" + item.getQuantity())
                );
            });

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}