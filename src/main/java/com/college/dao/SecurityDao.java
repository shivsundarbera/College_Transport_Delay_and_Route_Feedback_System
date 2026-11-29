package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.college.model.Security;


public class SecurityDao {
	
	public boolean addSecurity(Security security) {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "INSERT INTO security VALUES(?,?,?,?)";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, security.getSecurity_id());
			ps.setString(2, security.getSecurity_name());
			ps.setString(3, security.getSecurity_gmail());
			ps.setString(4, security.getSecurity_password());
			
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

	public String login(String email, String pass) {
		
		String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT SECURITY_ID, SECURITY_NAME FROM SECURITY "
		           + "WHERE SECURITY_GMAIL = ? AND SECURITY_PASSWORD = ?";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			se.setString(1, email);
			se.setString(2, pass);

			ResultSet rs = se.executeQuery();
			
			if(rs.next()) {
				return rs.getString("SECURITY_NAME");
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
