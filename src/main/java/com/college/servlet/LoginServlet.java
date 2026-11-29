package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.AdminDao;
import com.college.dao.SecurityDao;
import com.college.dao.StudentDao;
import com.college.model.Student;

@WebServlet("/loginInfo")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		String email = request.getParameter("email");
		String pass = request.getParameter("password");
		String type = request.getParameter("type");
		
		 if (email == null || pass == null || type == null
		            || email.isBlank() || pass.isBlank()) {
		        fail(request, response, "Please fill in all fields.");
		        return;
		  }
		
		HttpSession session = request.getSession();
		
		switch(type) {
		
		case "student":
			StudentDao sd = new StudentDao();
			Student student = sd.login(email, pass);
			
			if(student != null) {
				session.setAttribute("student", student);
				response.sendRedirect("student.jsp");
				return;
			}
			else {
				fail(request, response, "Gmail or password is incorrect.");
				return;
			}
			
		case "admin":
			AdminDao ad = new AdminDao();
			String admin_name = ad.login(email, pass);
			
			if(admin_name != null) {
				session.setAttribute("admin_name", admin_name);
				response.sendRedirect("admin.jsp");
				return;
			}
			else {
				fail(request, response, "Gmail or password is incorrect.");
				return;
			}
			
		case "security":
			SecurityDao sed = new SecurityDao();
			String security_name = sed.login(email, pass);
			
			if(security_name != null) {
				session.setAttribute("security_name", security_name);
				response.sendRedirect("tripFeedback.jsp");
				return;
			}
			else {
				fail(request, response, "Gmail or password is incorrect.");
				return;
			}
		
		}
		
		
		
		

        
    }
	private void fail(HttpServletRequest request, HttpServletResponse response, String msg)
	        throws IOException {
	    request.getSession().setAttribute("loginError", msg);
	    response.sendRedirect("login.jsp");
	}

}
