
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.BMI;
import util.DBConnection;

public class BMIDAO {

    // Save BMI
    public boolean saveBMI(BMI bmi) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bmi_tracker(user_id,height,weight,bmi,bmi_status) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bmi.getUserId());
            ps.setDouble(2, bmi.getHeight());
            ps.setDouble(3, bmi.getWeight());
            ps.setDouble(4, bmi.getBmi());
            ps.setString(5, bmi.getBmiStatus());

            int rows = ps.executeUpdate();

            if(rows > 0){
                status = true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    // Get Latest BMI
    public BMI getLatestBMI(int userId){

        BMI bmi = null;

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bmi_tracker WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                bmi = new BMI();

                bmi.setId(rs.getInt("id"));
                bmi.setUserId(rs.getInt("user_id"));
                bmi.setHeight(rs.getDouble("height"));
                bmi.setWeight(rs.getDouble("weight"));
                bmi.setBmi(rs.getDouble("bmi"));
                bmi.setBmiStatus(rs.getString("bmi_status"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return bmi;
    }
}