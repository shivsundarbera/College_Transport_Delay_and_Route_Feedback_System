package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.FeedbackDao;
import com.college.model.Feedback;
import com.college.model.Student;

@WebServlet("/feedbackDelete")
public class DeleteOldInfo extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		
		// 1. must be logged in as a student
		
		if (session == null || session.getAttribute("student") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Student s = (Student) session.getAttribute("student");
		String studentId = s.getStudent_id();        // use String.valueOf(...) if it is an int

		// 2. find today's old feedback again (don't trust the browser)
		FeedbackDao dao = new FeedbackDao();
		Feedback old = dao.getsTodaysFeedback(studentId);

		// 3. delete it
		if (old != null && dao.deleteOldInfo(old)) {
			session.setAttribute("StudentFeedbackMessage",
					"Old feedback deleted. You can submit feedback for another bus now.");
		} else {
			session.setAttribute("StudentFeedbackMessage", "No feedback found to delete.");
		}

		// 4. back to the feedback page
		response.sendRedirect("student.jsp");
	}
}
