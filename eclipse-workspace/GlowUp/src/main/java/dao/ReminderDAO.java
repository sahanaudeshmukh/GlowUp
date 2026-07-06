package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Reminder;
import util.DBConnection;

public class ReminderDAO {

    // Save Reminder
    public boolean saveReminder(Reminder reminder) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO reminders(user_id, reminder_title, reminder_time) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, reminder.getUserId());
            ps.setString(2, reminder.getReminderTitle());
            ps.setString(3, reminder.getReminderTime());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Get Latest Reminder
    public Reminder getLatestReminder(int userId) {

        Reminder reminder = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM reminders WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                reminder = new Reminder();

                reminder.setId(rs.getInt("id"));
                reminder.setUserId(rs.getInt("user_id"));
                reminder.setReminderTitle(rs.getString("reminder_title"));
                reminder.setReminderTime(rs.getString("reminder_time"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return reminder;
    }
}