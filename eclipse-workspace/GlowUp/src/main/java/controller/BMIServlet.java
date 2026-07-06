package controller;

import java.io.IOException;

import dao.BMIDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.BMI;
import model.User;

@WebServlet("/BMIServlet")
public class BMIServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        double height = Double.parseDouble(request.getParameter("height"));
        double weight = Double.parseDouble(request.getParameter("weight"));

        // Convert cm to meters
        double heightInMeters = height / 100.0;

        // BMI Formula
        double bmiValue = weight / (heightInMeters * heightInMeters);

        // Round to 2 decimal places
        bmiValue = Math.round(bmiValue * 100.0) / 100.0;

        String status;

        if (bmiValue < 18.5) {
            status = "Underweight";
        } else if (bmiValue < 25) {
            status = "Normal Weight";
        } else if (bmiValue < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        BMI bmi = new BMI();

        bmi.setUserId(user.getUserId());
        bmi.setHeight(height);
        bmi.setWeight(weight);
        bmi.setBmi(bmiValue);
        bmi.setBmiStatus(status);

        BMIDAO dao = new BMIDAO();

        boolean saved = dao.saveBMI(bmi);

        if (saved) {
            response.sendRedirect("bmi.jsp");
        } else {
            response.getWriter().println("Failed to save BMI details.");
        }
    }
}