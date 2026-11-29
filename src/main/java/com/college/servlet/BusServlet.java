package com.college.servlet;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.BusDao;
import com.college.dao.StudentDao;
import com.college.model.Bus;


@WebServlet("/busInfo")
public class BusServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		Bus bus = new Bus();
		
		bus.setBus_id(request.getParameter("id"));
		bus.setBus_number(request.getParameter("number"));
		bus.setStart_point(request.getParameter("startpoint"));
		bus.setEnd_point(request.getParameter("endpoint"));
		bus.setSchedule_time(request.getParameter("scheduletime"));
		bus.setRoute_id(request.getParameter("route_id"));
		bus.setRoute_name(request.getParameter("route_name"));
		
		HttpSession session = request.getSession();
		BusDao busDao= new BusDao();
		if (busDao.addBus(bus)) {
		    session.setAttribute("BusAddmessage", "Bus added successfully");
		} else {
		    session.setAttribute("BusAdderror", "Could not add the Bus. The email may already be registered.");
		}
		response.sendRedirect("admin.jsp");
		

        
    }


}
 


