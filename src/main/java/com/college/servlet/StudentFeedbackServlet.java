package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.FeedbackDao;
import com.college.dao.SaveResult;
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
		SaveResult result = feedbackDao.saveFeedback(feedback);

		// 3. react to the result  ← the switch
		switch (result) {

			case INSERTED:
				session.setAttribute("StudentFeedbackMessage", "Feedback submitted.");
				break;

			case SAME_BUS:
				session.setAttribute("oldFeedback", feedbackDao.getsTodaysFeedback(feedback.getStudent_id()));
				session.setAttribute("pendingFeedback", feedback);
				session.setAttribute("StudentFeedbackConfirm",
					"You already gave feedback for this bus today. Do you want to change it?");
				break;

			case OTHER_BUS:
				Feedback old = feedbackDao.getsTodaysFeedback(feedback.getStudent_id());
				session.setAttribute("oldFeedback", old);
				session.setAttribute("StudentFeedbackError",
					"You already gave feedback today for bus " + old.getBus_id()
					+ ". Delete it if you want to give feedback for another bus.");
				break;
		}

		// 4. one redirect at the end
		response.sendRedirect("student.jsp");
	}


}
