package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.college.model.Feedback;
import com.college.model.Student;

public class FeedbackDao {
	
	public SaveResult saveFeedback(Feedback feedback) {

		Feedback old = getsTodaysFeedback(feedback.getStudent_id());

		if (old == null) {                                    // no feedback today
			addStudent(feedback);
			return SaveResult.INSERTED;
		}

		if (old.getBus_id().equals(feedback.getBus_id())) {   // same bus: ask the student
			return SaveResult.SAME_BUS;
		}

		return SaveResult.OTHER_BUS;                          // different bus: blocked
	}
	
	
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
   
   
   
   public Feedback getsTodaysFeedback(String student_id) {
	   
	   String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
	   String u_name = "my_proj_test";
	   String pass = "my_proj_test";
		
	   String sql = "SELECT * FROM feedback WHERE student_id = ? AND created_at >= TRUNC(SYSDATE) AND created_at < TRUNC(SYSDATE)+1";
	   
	   try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, student_id);   // 1st ?
			
			ResultSet rs = ps.executeQuery();
			
			
			
			if(rs.next()) {
				Feedback feedback = new Feedback();
				feedback.setBus_id(rs.getString("bus_id"));
				feedback.setComment(rs.getString("FEEDBACK_MESSAGE"));
				feedback.setRating(rs.getInt("RATING"));
				feedback.setStudent_id(rs.getString("student_id"));
				return feedback;
			}
			
			 
			
			ps.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}

	   return null;
   }
   
   public boolean updateMassage(Feedback feedback) {
	   
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "UPDATE feedback SET FEEDBACK_MESSAGE = ?, RATING = ? WHERE student_id = ?";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, feedback.getComment()); 
			ps.setInt(2, feedback.getRating()); 
			ps.setString(3, feedback.getStudent_id());      
			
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
   
   public boolean deleteOldInfo(Feedback feedback) {
	   
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "DELETE FROM feedback WHERE student_id = ?";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			 
			ps.setString(1, feedback.getStudent_id());      
			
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
