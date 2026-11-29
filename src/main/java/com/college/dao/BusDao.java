package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.college.model.Bus;
import com.college.model.Route;
import com.college.model.Student;

public class BusDao {
	
   public boolean addBus(Bus bus) {
		
		String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name = "my_proj_test";
		String pass = "my_proj_test";
		
		String sql = "INSERT INTO bus VALUES(?,?,?,?)";
		String sql1 = "INSERT INTO route VALUES(?,?,?,?)";
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url, u_name, pass);
			
			PreparedStatement ps = con.prepareStatement(sql);
			PreparedStatement ps1 = con.prepareStatement(sql1);
			
			ps1.setString(1, bus.getRoute_id());
			ps1.setString(2, bus.getRoute_name());
			ps1.setString(3, bus.getStart_point());
			ps1.setString(4, bus.getEnd_point());
			
			
			ps.setString(1, bus.getBus_id());
			ps.setString(2, bus.getBus_number());
			ps.setString(3, bus.getSchedule_time());
			ps.setString(4, bus.getRoute_id());
			
			
			ps1.executeUpdate();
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
   
   public List<Bus> getAllBusIds() {
	    List<Bus> listBus = new ArrayList<>();
	    
	    String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT bus_id, bus_number FROM bus ORDER BY bus_number";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			

			ResultSet rs = se.executeQuery();
			
			
			
			while(rs.next()) {
				Bus bus = new Bus();
				bus.setBus_id(rs.getString("bus_id"));
				bus.setBus_number(rs.getString("bus_number"));
				listBus.add(bus);
				
			}
			
			se.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		

	   
	    return listBus;      
	}
   public List<Bus> getAllBusIdsForThisStudent(String route_id) {
	    List<Bus> listBus = new ArrayList<>();
	    
	    String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT bus_id, bus_number FROM bus WHERE route_id = ? ORDER BY bus_number";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			se.setString(1, route_id);

			ResultSet rs = se.executeQuery();
			
			
			
			while(rs.next()) {
				Bus bus = new Bus();
				bus.setBus_id(rs.getString("bus_id"));
				bus.setBus_number(rs.getString("bus_number"));
				listBus.add(bus);
				
			}
			
			se.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		

	   
	    return listBus;      
	}

}
