package controller;

import java.io.IOException;
import java.time.LocalDate;

import dao.MoodDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Mood;
import model.User;

@WebServlet("/MoodServlet")
public class MoodServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        String moodValue = request.getParameter("mood");

        String suggestion = "";

        switch (moodValue) {

            case "Happy":
                suggestion = "Keep smiling! Your positive energy is contagious.";
                break;

            case "Sad":
                suggestion = "Take a break, talk to someone you trust, and remember tomorrow is a new day.";
                break;

            case "Angry":
                suggestion = "Take a few deep breaths and go for a short walk.";
                break;

            case "Tired":
                suggestion = "Get enough sleep, stay hydrated, and don't skip meals.";
                break;

            default:
                suggestion = "Take care of yourself and have a wonderful day!";
        }

        Mood mood = new Mood();

        mood.setUserId(user.getUserId());
        mood.setMood(moodValue);
        mood.setMoodDate(LocalDate.now().toString());
        mood.setSuggestion(suggestion);

        MoodDAO dao = new MoodDAO();

        boolean status = dao.saveMood(mood);

        if (status) {
            response.sendRedirect("moodTracker.jsp");
        } else {
            response.getWriter().println("Failed to save mood.");
        }
    }
}