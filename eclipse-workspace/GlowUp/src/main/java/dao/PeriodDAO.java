package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Period;
import util.DBConnection;
import java.time.LocalDate;

public class PeriodDAO {

    public boolean savePeriod(Period period) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO period_tracker(user_id, last_period_date, cycle_length, period_length) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, period.getUserId());
            ps.setString(2, period.getLastPeriodDate());
            ps.setInt(3, period.getCycleLength());
            ps.setInt(4, period.getPeriodLength());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public Period getLatestPeriod(int userId) {

        Period period = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM period_tracker WHERE user_id=? ORDER BY id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                period = new Period();

                period.setId(rs.getInt("id"));
                period.setUserId(rs.getInt("user_id"));
                period.setLastPeriodDate(rs.getString("last_period_date"));
                period.setCycleLength(rs.getInt("cycle_length"));
                period.setPeriodLength(rs.getInt("period_length"));
                LocalDate lastDate = LocalDate.parse(period.getLastPeriodDate());

                LocalDate nextPeriod = lastDate.plusDays(period.getCycleLength());

                LocalDate ovulation = nextPeriod.minusDays(14);

                LocalDate fertileStart = ovulation.minusDays(5);

                LocalDate fertileEnd = ovulation.plusDays(1);

                period.setNextPeriodDate(nextPeriod.toString());
                period.setOvulationDate(ovulation.toString());
                period.setFertileStart(fertileStart.toString());
                period.setFertileEnd(fertileEnd.toString());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return period;
    }
}