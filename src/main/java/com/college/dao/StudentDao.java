package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.college.model.Bus;
import com.college.model.Student;

public class StudentDao {
	
	public boolean addStudent(Student student) {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "INSERT INTO student VALUES(?,?,?,?,?)";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, student.getStudent_id());
			ps.setString(2, student.getStudent_name());
			ps.setString(3, student.getStudent_gmail());
			ps.setString(4, student.getStudent_password());
			ps.setString(5, student.getRoute_id());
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

	public Student login(String email, String pass) {
		
		String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT student_id, student_name, route_id FROM student "
		           + "WHERE student_gmail = ? AND student_password = ?";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			se.setString(1, email);
			se.setString(2, pass);

			ResultSet rs = se.executeQuery();
			Student student = new Student();
			if(rs.next()) {
				student.setStudent_name(rs.getString("student_name"));   
				student.setStudent_id(rs.getString("student_id")); 
				student.setRoute_id(rs.getString("route_id"));
				return student;
			}
			
			se.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	 


}
