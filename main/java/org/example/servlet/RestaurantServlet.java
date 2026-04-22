package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Entity.Restaurant;
import org.example.dao.RestaurantDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "/restaurants", value = "/restaurants")
public class RestaurantServlet extends HttpServlet {
    private final RestaurantDAO restaurantDAO = new RestaurantDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        List<Restaurant> restaurants = restaurantDAO.findAll();

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + "Restaurants" + "</h1>");
        out.println("<h3>" + "Available Restaurants:" + "</h3>");

        for (Restaurant rest  : restaurants) {
            out.println("<li><a href='dishes?id=" + rest.getId() + "'>" + rest.getName() + "</a></li>");        }

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String restaurantName = request.getParameter("name");

        if (!restaurantName.isEmpty()) {
            Restaurant newRest = Restaurant.builder()
                    .name(restaurantName)
                    .build();

            restaurantDAO.save(newRest);
        }

        response.sendRedirect("restaurants");
    }
}
