package controller;

import java.io.IOException;

import dao.ReminderDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Reminder;
import model.User;

@WebServlet("/ReminderServlet")
public class ReminderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        String title = request.getParameter("title");
        String time = request.getParameter("time");

        Reminder reminder = new Reminder();

        reminder.setUserId(user.getUserId());
        reminder.setReminderTitle(title);
        reminder.setReminderTime(time);

        ReminderDAO dao = new ReminderDAO();

        boolean status = dao.saveReminder(reminder);

        if (status) {
            response.sendRedirect("reminder.jsp");
        } else {
            response.getWriter().println("Failed to save reminder.");
        }
    }
}