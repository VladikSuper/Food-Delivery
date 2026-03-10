package org.example;

import org.example.dao.*;
import org.example.Service.OrderService;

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
                    .name("Ivan")
                    .email("ivan@example.com")
                    .build();
            userDAO.save(user);
            System.out.println("Пользователь сохранен с ID: " + user.getId());

            Restaurant rest = Restaurant.builder()
                    .name("Burger King")
                    .build();

            Dish dish1 = Dish.builder().name("Whopper").price(15.0).restaurant(rest).build();
            Dish dish2 = Dish.builder().name("Fries").price(5.0).restaurant(rest).build();

            rest.getMenu().add(dish1);
            rest.getMenu().add(dish2);

            restaurantDAO.save(rest);
            System.out.println("Ресторан и меню сохранены, ID: " + rest.getId());

            Long whopperId = dishDAO.findAll().get(0).getId();
            Long friesId = dishDAO.findAll().get(1).getId();

            Map<Long, Integer> basket = new HashMap<>();
            basket.put(whopperId, 2); // 2 Воппера
            basket.put(friesId, 1);   // 1 Картошка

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