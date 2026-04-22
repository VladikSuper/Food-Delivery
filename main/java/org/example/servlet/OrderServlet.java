package org.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Entity.User;
import org.example.dao.UserDAO;
import org.example.Service.OrderService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/create-order")
public class OrderServlet extends HttpServlet {

    private final OrderService orderService = new OrderService();
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String userEmail = req.getParameter("userEmail");
        String restaurantIdStr = req.getParameter("restaurantId");

        User user = userDAO.findByEmail(userEmail);
        if (user == null) {
            out.println("<h2>Error: User with email " + userEmail + " not found!</h2>");
            out.println("<a href='order-step1'>Return to start</a>");
            return;
        }

        String[] dishIds = req.getParameterValues("dishId");
        String[] quantities = req.getParameterValues("quantity");

        if (dishIds == null || dishIds.length == 0) {
            out.println("<h2>Error: No dishes selected!</h2>");
            return;
        }

        Map<Long, Integer> itemsMap = new HashMap<>();
        try {
            for (int i = 0; i < dishIds.length; i++) {
                Long dId = Long.valueOf(dishIds[i]);
                Integer qty = Integer.valueOf(quantities[i]);

                if (qty > 0) {
                    itemsMap.put(dId, qty);
                }
            }

            orderService.createOrder(user.getId(), Long.valueOf(restaurantIdStr), itemsMap);

            out.println("<html><body>");
            out.println("<h1>Order Placed Successfully!</h1>");
            out.println("<p>Thank you, <b>" + user.getName() + "</b>. Your order is being processed.</p>");
            out.println("<p><a href='index.html'>Go back to Main Page</a></p>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h2>Error while processing order:</h2>");
            out.println("<pre>" + e.getMessage() + "</pre>");
            e.printStackTrace();
        }
    }
}