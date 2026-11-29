package com.college.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;

import com.college.model.Student;
import com.college.model.Trip;

public class TripFeedbackDao {
	
   public boolean addTrip(Trip trip) {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "INSERT INTO trip (bus_id, ARRIVAL_TIME) VALUES(?,?)";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			LocalTime time = LocalTime.parse(trip.getArrival_time());      
			Timestamp  ts = Timestamp.valueOf(LocalDate.now().atTime(time)); 
			
			ps.setString(1, trip.getBus_id());
			ps.setTimestamp(2, ts);
			
			ps.executeUpdate();
			
			
			ps.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return true;
	}

}
