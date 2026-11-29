package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDao {
	
   public String login(String email, String pass) {
		
		String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT admin_id, admin_name FROM admin "
		           + "WHERE admin_gmail = ? AND admin_password = ?";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			se.setString(1, email);
			se.setString(2, pass);

			ResultSet rs = se.executeQuery();
			
			if(rs.next()) {
				return rs.getString("admin_name");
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
