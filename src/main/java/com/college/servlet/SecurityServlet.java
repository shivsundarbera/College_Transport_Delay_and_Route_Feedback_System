package com.college.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.college.dao.SecurityDao;

import com.college.model.Security;


@WebServlet("/securityInfo")
public class SecurityServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
		
		Security security = new Security();  
		
		security.setSecurity_id(request.getParameter("id"));
		security.setSecurity_gmail(request.getParameter("gmail"));
		security.setSecurity_name(request.getParameter("name"));
		security.setSecurity_password(request.getParameter("password"));
		
		HttpSession session = request.getSession();
		
		SecurityDao securityDao = new SecurityDao();
		if (securityDao.addSecurity(security)) {
		    session.setAttribute("message", "Security guard added successfully");
		} else {
		    session.setAttribute("error", "Could not add the security guard. The email may already be registered.");
		}
		response.sendRedirect("admin.jsp");

        
    }


}

