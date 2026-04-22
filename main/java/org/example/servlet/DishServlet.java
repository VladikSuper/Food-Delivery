package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.Entity.Dish;
import org.example.dao.DishDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "/dishes", value = "/dishes")
public class DishServlet extends HttpServlet {
    private final DishDAO dishDAO =  new DishDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        List<Dish> dishes = dishDAO.findAllDishInRestaurant(Long.valueOf(request.getParameter("id")));

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + "Menu restaurant" + "</h1>");
        out.println("<h3>" + "Menu:" + "</h3>");

        for (Dish dish : dishes) {
            out.println("<h3>" + dish.getName() + "</h3>");
        }

        out.println("</body></html>");
    }
}
