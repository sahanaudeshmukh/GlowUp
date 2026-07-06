
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Mood;
import util.DBConnection;

public class MoodDAO {

    // Save Mood
    public boolean saveMood(Mood mood) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO mood_tracker(user_id,mood,mood_date,suggestion) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, mood.getUserId());
            ps.setString(2, mood.getMood());
            ps.setString(3, mood.getMoodDate());
            ps.setString(4, mood.getSuggestion());

            int rows = ps.executeUpdate();

            if(rows > 0){
                status = true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    // Get Latest Mood
    public Mood getLatestMood(int userId){

        Mood mood = null;

        try{

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM mood_tracker WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                mood = new Mood();

                mood.setId(rs.getInt("id"));
                mood.setUserId(rs.getInt("user_id"));
                mood.setMood(rs.getString("mood"));
                mood.setMoodDate(rs.getString("mood_date"));
                mood.setSuggestion(rs.getString("suggestion"));

            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return mood;
    }
}