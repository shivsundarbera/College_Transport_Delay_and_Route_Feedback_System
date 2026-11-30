<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.college.dao.BusDao, com.college.model.Bus" %>
<%@ page import="com.college.model.Student" %>
<%@ page import="java.util.List, com.college.dao.BusDao, com.college.model.Bus, com.college.model.Feedback" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Give Feedback</title>
<link rel="stylesheet" href="style/form.css?v=3">
</head>
<body class="has-topbar">

<div class="topbar">
    <div class="title">🚌 College Bus</div>
    <div class="right">
        <span class="welcome">Welcome, ${sessionScope.student.student_name}</span>
        <form action="logout" method="post">
            <button type="submit">Logout</button>
        </form>
    </div>
</div>

<%
Student s = (Student) session.getAttribute("student");
String route_id = s.getRoute_id();
List<Bus> buses = new BusDao().getAllBusIdsForThisStudent(route_id);
%>

<form class="form-card narrow" action="feedbackInfo" method="post">
    <h2>💬 Give Feedback</h2>
    <p class="subtitle">Tell us about your bus and route experience.</p>

    <label for="busId">Bus</label>
    <select name="busId" id="busId" required>
        <option value="">-- Select your bus --</option>
        <% for (Bus b : buses) { %>
            <option value="<%= b.getBus_id() %>"><%= b.getBus_id() %> - <%= b.getBus_number() %></option>
        <% } %>
    </select>

    <label for="rating">Rating</label>
    <select name="rating" id="rating" required>
        <option value="">-- Select rating --</option>
        <option value="1">1 - Very Poor</option>
        <option value="2">2 - Poor</option>
        <option value="3">3 - Average</option>
        <option value="4">4 - Good</option>
        <option value="5">5 - Excellent</option>
    </select>

    <label for="feedback">Your feedback</label>
    <textarea name="feedback" id="feedback" rows="6" maxlength="500"
              placeholder="Tell us about the delay, driver, or route..." required></textarea>

    <button type="submit">Submit Feedback</button>
</form>

<%
    String stuFeeErr     = (String) session.getAttribute("StudentFeedbackError");
    String stuFeeConfirm = (String) session.getAttribute("StudentFeedbackConfirm");
    String stuFeeMsg     = (String) session.getAttribute("StudentFeedbackMessage");

    session.removeAttribute("StudentFeedbackError");
    session.removeAttribute("StudentFeedbackConfirm");
    session.removeAttribute("StudentFeedbackMessage");
%>

<%-- 1) different bus today: message + Delete button --%>
<% if (stuFeeErr != null) { %>
<div class="overlay">
    <div class="error-box">
        <div class="icon">⚠️</div>
        <p><%= stuFeeErr %></p>
        <form action="feedbackDelete" method="post" class="box-form">
            <button type="submit" class="btn-danger">Delete old feedback</button>
        </form>
        <a href="student.jsp" class="btn-secondary">Cancel</a>
    </div>
</div>
<% } %>

<%
    Feedback oldFb = (Feedback) session.getAttribute("oldFeedback");
%>



<%-- 2) same bus today: Yes / No --%>
<% if (stuFeeConfirm != null) { %>
<div class="overlay">
    <div class="error-box">
        <div class="icon">❓</div>
        <p><%= stuFeeConfirm %></p>
        <% if (oldFb != null) { %>
        <div class="old-fb">
            <strong>Your Old message:</strong>
            <div class="old-text"><%= oldFb.getComment() %></div>
        </div>
        <% } %>
        <form action="feedbackUpdate" method="post" class="box-form">
            <button type="submit" name="answer" value="yes" class="btn-yes">Yes, change it</button>
            <button type="submit" name="answer" value="no" class="btn-no">No, keep old</button>
        </form>
    </div>
</div>
<% } %>

<%-- 3) success message --%>
<% if (stuFeeMsg != null) { %>
<div class="overlay">
    <div class="error-box success-box">
        <div class="icon">✅</div>
        <p><%= stuFeeMsg %></p>
        <a href="student.jsp">Ok</a>
    </div>
</div>
<% } %>

</body>
</html>