package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.StudentDao;
import com.college.model.Student;

@WebServlet("/studentInfo")
public class StudentRegisterServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		Student student = new Student();
		
		student.setStudent_id(request.getParameter("id"));
		student.setStudent_gmail(request.getParameter("gmail"));
		student.setStudent_name(request.getParameter("name"));
		student.setStudent_password(request.getParameter("password"));
		student.setRoute_id(request.getParameter("routeId"));
		
		HttpSession session = request.getSession();
		
		StudentDao studentdao = new StudentDao();
		if (studentdao.addStudent(student)) {
		    session.setAttribute("StudentRegistermessage", "Student added successfully");
		} else {
		    session.setAttribute("StudentRegistererror", "Could not add the Student");
		}
		response.sendRedirect("login.jsp");

        
    }


}
