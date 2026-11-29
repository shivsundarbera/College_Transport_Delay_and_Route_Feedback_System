package com.college.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.college.model.Route;

public class RouteDao {
	
	public List<Route> getAllRoutes() {
	    List<Route> listRoute = new ArrayList<>();
	    
	    String url2 = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
		String u_name2 = "my_proj_test";
		String pass2 = "my_proj_test";
		
		String sql = "SELECT route_id, route_name FROM route ORDER BY route_name";
		
		
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection con = DriverManager.getConnection(url2, u_name2, pass2);
			
			PreparedStatement se = con.prepareStatement(sql);
			

			ResultSet rs = se.executeQuery();
			
			
			
			while(rs.next()) {
				Route route = new Route();
				route.setRoute_id(rs.getString("route_id"));
				route.setRoute_name(rs.getString("route_name"));
				listRoute.add(route);
				
			}
			
			se.close();
			con.close();
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		

	   
	    return listRoute;      
	}

}
