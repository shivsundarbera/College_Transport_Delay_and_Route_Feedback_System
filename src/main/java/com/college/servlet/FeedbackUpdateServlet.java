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

@WebServlet("/feedbackUpdate")
public class FeedbackUpdateServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. must be logged in as a student
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("student") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		// 2. what did the student click, and is there a waiting feedback?
		String answer = request.getParameter("answer");
		Feedback pending = (Feedback) session.getAttribute("pendingFeedback");

		if (pending == null) {                       // direct visit or already answered
			response.sendRedirect("feedback.jsp");
			return;
		}

		// 3. act on the answer
		if ("yes".equals(answer)) {
			new FeedbackDao().updateMassage(pending);
			session.setAttribute("StudentFeedbackMessage", "Your feedback was updated.");
		} else {
			session.setAttribute("StudentFeedbackMessage", "Your old feedback was kept.");
		}

		// 4. clean up, then go back to the feedback page
		session.removeAttribute("pendingFeedback");
		response.sendRedirect("student.jsp");
	}
}
