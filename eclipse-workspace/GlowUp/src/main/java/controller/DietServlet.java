package controller;

import java.io.IOException;
import java.time.LocalDate;

import dao.DietDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Diet;
import model.User;

@WebServlet("/DietServlet")
public class DietServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        String goal = request.getParameter("goal");
        String dietPlan = "";

        switch (goal) {

        case "Weight Loss":
            dietPlan = "Breakfast: Oats & Fruits | Lunch: Brown Rice + Dal + Salad | Snack: Green Tea & Nuts | Dinner: Soup & Grilled Vegetables";
            break;

        case "Weight Gain":
            dietPlan = "Breakfast: Eggs & Milk | Lunch: Rice + Chicken + Vegetables | Snack: Banana Shake | Dinner: Chapati + Paneer";
            break;

        case "Maintain Weight":
            dietPlan = "Breakfast: Idli/Poha | Lunch: Balanced Meal | Snack: Fruits | Dinner: Chapati + Dal + Vegetables";
            break;

        default:
            dietPlan = "Eat a balanced diet, stay hydrated, and avoid junk food.";
        }

        Diet diet = new Diet();

        diet.setUserId(user.getUserId());
        diet.setGoal(goal);
        diet.setDietPlan(dietPlan);
        diet.setCreatedDate(LocalDate.now().toString());

        DietDAO dao = new DietDAO();

        boolean status = dao.saveDiet(diet);

        if (status) {
            response.sendRedirect("diet.jsp");
        } else {
            response.getWriter().println("Failed to save diet plan.");
        }
    }
}