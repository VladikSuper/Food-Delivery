package org.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Entity.Dish;
import org.example.dao.DishDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/order-step2")
public class OrderStep2Servlet extends HttpServlet {
    DishDAO dishDAO = new DishDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String userEmail = req.getParameter("userEmail");
        String restaurantIdStr = req.getParameter("restaurantId");
        String itemsCountStr = req.getParameter("itemsCount");

        Long restaurantId = Long.valueOf(restaurantIdStr);
        int itemsCount = Integer.parseInt(itemsCountStr);

        List<Dish> menu = dishDAO.findAllDishInRestaurant(restaurantId);

        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h1>Step 2: Selection for " + userEmail + "</h1>");

        out.println("<h3>Available Menu:</h3>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Price</th></tr>");
        for (Dish d : menu) {
            out.println("<tr><td>" + d.getId() + "</td><td>" + d.getName() + "</td><td>" + d.getPrice() + "</td></tr>");
        }
        out.println("</table><br><hr>");

        out.println("<form action='create-order' method='post'>");

        out.println("<input type='hidden' name='userEmail' value='" + userEmail + "'>");
        out.println("<input type='hidden' name='restaurantId' value='" + restaurantId + "'>");

        out.println("<h3>Enter Dish IDs and Quantities:</h3>");
        for (int i = 0; i < itemsCount; i++) {
            out.println("<p>Position " + (i + 1) + ": ");
            out.println("Dish ID: <input type='number' name='dishId' placeholder='Enter ID' required> ");
            out.println("Quantity: <input type='number' name='quantity' value='1' min='1' required>");
            out.println("</p>");
        }

        out.println("<button type='submit'>Place Order</button>");
        out.println("</form>");

        out.println("<br><a href='order-step1'>Back to Step 1</a>");
        out.println("</body></html>");
    }
}
