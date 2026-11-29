package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.college.model.Feedback;
import com.college.model.Student;

public class FeedbackDao {
	
   public boolean addStudent(Feedback feedback) {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "INSERT INTO feedback (student_id, bus_id, rating, feedback_message) VALUES(?,?,?,?)";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, feedback.getStudent_id());   // 1st ?
			ps.setString(2, feedback.getBus_id());       // 2nd ?
			ps.setInt(3, feedback.getRating());         // 3rd ?
			ps.setString(4, feedback.getComment());     // 4th ?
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
