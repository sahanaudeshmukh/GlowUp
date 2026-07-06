package controller;

import java.io.IOException;
import java.time.LocalDate;

import dao.ExerciseDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Exercise;
import model.User;

@WebServlet("/ExerciseServlet")
public class ExerciseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        String goal = request.getParameter("goal");
        String exercisePlan = "";

        switch (goal) {

        case "Weight Loss":
            exercisePlan = "30 min Brisk Walking, 20 min Jogging, 15 min Jump Rope, 10 min Stretching";
            break;

        case "Weight Gain":
            exercisePlan = "Weight Training, Push-ups, Squats, Deadlifts, Light Cardio";
            break;

        case "Flexibility":
            exercisePlan = "30 min Yoga, Full Body Stretching, Breathing Exercises";
            break;

        case "General Fitness":
            exercisePlan = "Walking, Cycling, Light Cardio, Yoga";
            break;

        default:
            exercisePlan = "Exercise at least 30 minutes daily.";
        }

        Exercise exercise = new Exercise();

        exercise.setUserId(user.getUserId());
        exercise.setGoal(goal);
        exercise.setExercisePlan(exercisePlan);
        exercise.setCreatedDate(LocalDate.now().toString());

        ExerciseDAO dao = new ExerciseDAO();

        boolean status = dao.saveExercise(exercise);

        if (status) {
            response.sendRedirect("exercise.jsp");
        } else {
            response.getWriter().println("Failed to save exercise plan.");
        }
    }
}