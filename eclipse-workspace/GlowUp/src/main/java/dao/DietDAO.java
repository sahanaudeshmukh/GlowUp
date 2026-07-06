package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Diet;
import util.DBConnection;

public class DietDAO {

    // Save Diet Plan
    public boolean saveDiet(Diet diet) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO diet_planner(user_id,goal,diet_plan,created_date) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, diet.getUserId());
            ps.setString(2, diet.getGoal());
            ps.setString(3, diet.getDietPlan());
            ps.setString(4, diet.getCreatedDate());

            int rows = ps.executeUpdate();

            if(rows > 0){
                status = true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    // Get Latest Diet Plan
    public Diet getLatestDiet(int userId){

        Diet diet = null;

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM diet_planner WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                diet = new Diet();

                diet.setId(rs.getInt("id"));
                diet.setUserId(rs.getInt("user_id"));
                diet.setGoal(rs.getString("goal"));
                diet.setDietPlan(rs.getString("diet_plan"));
                diet.setCreatedDate(rs.getString("created_date"));

            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return diet;
    }
}
