package controller;

import java.io.IOException;

import dao.PeriodDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Period;
import model.User;

@WebServlet("/PeriodServlet")
public class PeriodServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        Period period = new Period();

        period.setUserId(user.getUserId());
        period.setLastPeriodDate(request.getParameter("lastPeriodDate"));
        period.setCycleLength(Integer.parseInt(request.getParameter("cycleLength")));
        period.setPeriodLength(Integer.parseInt(request.getParameter("periodLength")));

        PeriodDAO dao = new PeriodDAO();

        boolean status = dao.savePeriod(period);

        if (status) {
            response.sendRedirect("periodTracker.jsp");
        } else {
            response.getWriter().println("Failed to save period details.");
        }
    }
}