<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.college.dao.RouteDao, com.college.model.Route" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Student Registration</title>
<link rel="stylesheet" href="style/form.css">
<style>
    .form-card { max-width: 440px; }
</style>
</head>
<body>

<%
    List<Route> routes = new RouteDao().getAllRoutes();
%>

<form class="form-card" action="studentInfo" method="post">
    <h2>🎓 Student Registration</h2>
    <p class="subtitle">Create your account to give bus feedback.</p>

    <label for="id">Student ID</label>
    <input type="text" id="id" name="id" placeholder="e.g. 101" required>

    <label for="name">Student Name</label>
    <input type="text" id="name" name="name" placeholder="Full name" required>

    <label for="gmail">Gmail</label>
    <input type="email" id="gmail" name="gmail" placeholder="you@gmail.com" required>

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="Password" required>

    <label for="routeId">Your Route</label>
    <select id="routeId" name="routeId" required>
        <option value="">-- Select your route --</option>
        <% for (Route r : routes) { %>
            <option value="<%= r.getRoute_id() %>">
                <%= r.getRoute_id() %> - <%= r.getRoute_name() %>
            </option>
        <% } %>
    </select>

    <button type="submit">Register</button>
    <a class="back-link" href="login.jsp">&larr; Already registered? Login</a>
</form>

</body>
</html>