
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Water;
import util.DBConnection;

public class WaterDAO {

    // Save water intake
    public boolean saveWater(Water water) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO water_tracker(user_id,intake_date,glasses) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, water.getUserId());
            ps.setString(2, water.getIntakeDate());
            ps.setInt(3, water.getGlasses());

            int rows = ps.executeUpdate();

            if(rows > 0){
                status = true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    // Get latest water record
    public Water getLatestWater(int userId){

        Water water = null;

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM water_tracker WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                water = new Water();

                water.setId(rs.getInt("id"));
                water.setUserId(rs.getInt("user_id"));
                water.setIntakeDate(rs.getString("intake_date"));
                water.setGlasses(rs.getInt("glasses"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return water;
    }
}