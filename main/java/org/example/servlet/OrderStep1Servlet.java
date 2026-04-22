package org.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Entity.Restaurant;
import org.example.dao.RestaurantDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/order-step1")
public class OrderStep1Servlet extends HttpServlet {
    private final RestaurantDAO restaurantDAO = new RestaurantDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        List<Restaurant> restaurants = restaurantDAO.findAll();

        out.println("<html><body>");
        out.println("<h1>Create New Order</h1>");
        out.println("<form action='order-step2' method='post'>");

        out.println("<p><label>Your Email:</label><br>");
        out.println("<input type='email' name='userEmail' placeholder='example@mail.com' required></p>");

        out.println("<p><label>Select Restaurant:</label><br>");
        out.println("<select name='restaurantId' required>");
        for (Restaurant r : restaurants) {
            out.println("<option value='" + r.getId() + "'>" + r.getName() + "</option>");
        }
        out.println("</select></p>");

        out.println("<p><label>How many different dishes?</label><br>");
        out.println("<input type='number' name='itemsCount' min='1' max='10' value='1'></p>");

        out.println("<button type='submit'>Next Step</button>");
        out.println("</form></body></html>");
    }
}
