package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.FeedbackDao;
import com.college.dao.StudentDao;
import com.college.model.Feedback;
import com.college.model.Student;

@WebServlet("/feedbackInfo")
public class StudentFeedbackServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		HttpSession session = request.getSession();;
		
		
		Student s = (Student) session.getAttribute("student");
		String student_id = s.getStudent_id();
		
		Feedback feedback = new Feedback();
		
		feedback.setBus_id(request.getParameter("busId"));
		feedback.setComment(request.getParameter("feedback"));
		feedback.setRating(Integer.parseInt(request.getParameter("rating")));
		feedback.setStudent_id(student_id);
		
		
		FeedbackDao feedbackDao = new FeedbackDao();
		if(feedbackDao.addStudent(feedback)) {
			
			response.sendRedirect("student.jsp");
			return;
			
		}
		else {
			fail(request, response, "Toady you already give one feedback with anothe bus number you can give another feedbck tommorow");
			return;
		}

        
    }
	private void fail(HttpServletRequest request, HttpServletResponse response, String msg)
	        throws IOException {
	    request.getSession().setAttribute("StudentFeedbackError", msg);
	    response.sendRedirect("student.jsp");
	}


}
