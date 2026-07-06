
package controller;

import java.io.IOException;
import java.time.LocalDate;

import dao.WaterDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import model.Water;

@WebServlet("/WaterServlet")
public class WaterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        Water water = new Water();

        water.setUserId(user.getUserId());
        water.setIntakeDate(LocalDate.now().toString());
        water.setGlasses(Integer.parseInt(request.getParameter("glasses")));

        WaterDAO dao = new WaterDAO();

        boolean status = dao.saveWater(water);

        if (status) {
            response.sendRedirect("waterTracker.jsp");
        } else {
            response.getWriter().println("Failed to save water intake.");
        }
    }
}