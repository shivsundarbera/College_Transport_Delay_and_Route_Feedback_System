package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.college.model.FeedbackRecord;
import com.college.model.Report;


public class ReportDao {
	
   public List<Report> getReportInfo() {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "SELECT r.route_id,\r\n"
				+ "       r.route_name,\r\n"
				+ "       b.bus_id,\r\n"
				+ "       TO_CHAR(t.arrival_time, 'YYYY-MM-DD') AS trip_date,\r\n"
				+ "       TO_CHAR(t.arrival_time, 'HH24:MI')    AS arrival,\r\n"
				+ "       b.scheduling_time                      AS scheduled,\r\n"
				+ "       ROUND((CAST(t.arrival_time AS DATE)\r\n"
				+ "             - TO_DATE(TO_CHAR(t.arrival_time, 'YYYY-MM-DD') || ' ' || b.scheduling_time,\r\n"
				+ "                       'YYYY-MM-DD HH24:MI')) * 1440) AS delay_min\r\n"
				+ "FROM trip t\r\n"
				+ "JOIN bus b   ON b.bus_id   = t.bus_id\r\n"
				+ "JOIN route r ON r.route_id = b.route_id\r\n"
				+ "WHERE t.arrival_time >= TRUNC(SYSDATE) - 4\r\n"
				+ "  AND t.arrival_time <  TRUNC(SYSDATE) + 1\r\n"
				+ "ORDER BY r.route_id, b.bus_id, t.arrival_time";
		
		List<Report> lr = new ArrayList<>();
		
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Report r = new Report();
				
				r.setRoute_id(rs.getString("route_id"));
                r.setRoute_name(rs.getString("route_name"));
                r.setBus_id(rs.getString("bus_id"));
                r.setTrip_date(rs.getString("trip_date"));
                r.setArrival(rs.getString("arrival"));
                r.setScheduled(rs.getString("scheduled"));
                r.setDelay(rs.getInt("delay_min"));
                
                lr.add(r);
				
			}
			
			
			
			ps.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return lr;
	}
   
   public List<FeedbackRecord> getFeedbackRecords() {

	    String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
	    String u_name = "my_proj_test";
	    String pass = "my_proj_test";

	    String sql = "SELECT r.route_id, r.route_name, f.student_id, f.bus_id, "
	            + "TO_CHAR(f.created_at, 'YYYY-MM-DD') AS fb_date, "
	            + "f.rating, f.feedback_message "
	            + "FROM feedback f "
	            + "JOIN bus b ON b.bus_id = f.bus_id "
	            + "JOIN route r ON r.route_id = b.route_id "
	            + "WHERE f.created_at >= TRUNC(SYSDATE) - 4 "
	            + "AND f.created_at < TRUNC(SYSDATE) + 1 "
	            + "ORDER BY r.route_id, f.created_at";

	    List<FeedbackRecord> list = new ArrayList<>();

	    try {
	        Class.forName("oracle.jdbc.OracleDriver");

	        try (Connection con = DriverManager.getConnection(url, u_name, pass);
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                FeedbackRecord f = new FeedbackRecord();
	                f.setRoute_id(rs.getString("route_id"));
	                f.setRoute_name(rs.getString("route_name"));
	                f.setStudent_id(rs.getString("student_id"));
	                f.setBus_id(rs.getString("bus_id"));
	                f.setFb_date(rs.getString("fb_date"));
	                f.setRating(rs.getInt("rating"));
	                f.setFeedback_message(rs.getString("feedback_message"));
	                list.add(f);
	            }
	        }
	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	    return list;
	}

}
