<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.college.dao.BusDao, com.college.model.Bus" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Give Feedback</title>
<link rel="stylesheet" href="style/form.css">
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
    List<Bus> buses = new BusDao().getAllBusIds();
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

</body>
</html>