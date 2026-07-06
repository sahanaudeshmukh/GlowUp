package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Exercise;
import util.DBConnection;

public class ExerciseDAO {

    // Save Exercise Plan
    public boolean saveExercise(Exercise exercise) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO exercise_planner(user_id,goal,exercise_plan,created_date) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, exercise.getUserId());
            ps.setString(2, exercise.getGoal());
            ps.setString(3, exercise.getExercisePlan());
            ps.setString(4, exercise.getCreatedDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Get Latest Exercise Plan
    public Exercise getLatestExercise(int userId) {

        Exercise exercise = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM exercise_planner WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                exercise = new Exercise();

                exercise.setId(rs.getInt("id"));
                exercise.setUserId(rs.getInt("user_id"));
                exercise.setGoal(rs.getString("goal"));
                exercise.setExercisePlan(rs.getString("exercise_plan"));
                exercise.setCreatedDate(rs.getString("created_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exercise;
    }
}