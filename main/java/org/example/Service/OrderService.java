package org.example.Service;

import org.example.Entity.*;
import org.example.dao.DishDAO;
import org.example.dao.OrderDAO;
import org.example.dao.RestaurantDAO;
import org.example.dao.UserDAO;

import java.util.ArrayList;
import java.util.Map;

public class OrderService {
    private final UserDAO userDAO = new UserDAO();
    private final RestaurantDAO restaurantDAO = new RestaurantDAO();
    private final DishDAO dishDAO = new DishDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    public void createOrder(Long userId, Long restaurantId, Map<Long, Integer> dishesId) {
        User user = userDAO.findByID(userId);
        Restaurant restaurant = restaurantDAO.findById(restaurantId);

        Order order = Order.builder()
                .user(user)
                .restaurant(restaurant)
                .status("NEW")
                .items(new ArrayList<>())
                .build();

        double totalOrderPrice = 0;

        for (Map.Entry<Long, Integer> entry : dishesId.entrySet()) {
            Long dishId = entry.getKey();
            Integer quantity = entry.getValue();

            Dish dish = dishDAO.findById(dishId);

            OrderItem item = OrderItem.builder()
                    .quantity(quantity)
                    .dish(dish)
                    .priceAtPurchase(dish.getPrice())
                    .build();

            order.addOrderItem(item);

            totalOrderPrice += dish.getPrice();
        }

        order.setTotalPrice(totalOrderPrice);
        orderDAO.save(order);
    }
}
