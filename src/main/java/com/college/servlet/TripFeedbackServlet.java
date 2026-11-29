package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.StudentDao;
import com.college.dao.TripFeedbackDao;
import com.college.model.Student;
import com.college.model.Trip;

@WebServlet("/tripInfo")
public class TripFeedbackServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		Trip trip = new Trip();
		
		
		
		trip.setBus_id(request.getParameter("busId"));
		trip.setArrival_time(request.getParameter("arrival_time"));
		
		
		
		HttpSession session = request.getSession();
		
		TripFeedbackDao tripFeedbackDao = new TripFeedbackDao();
		if (tripFeedbackDao.addTrip(trip)) {
		    session.setAttribute("StudentRegistermessage", "Student added successfully");
		} else {
		    session.setAttribute("StudentRegistererror", "Could not add the Student");
		}
		response.sendRedirect("tripFeedback.jsp");

        
    }


}

