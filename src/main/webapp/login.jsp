<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login</title>
<link rel="stylesheet" href="style/login.css">
</head>
<body>

<div class="brand">
    <div class="icon">🚌</div>
    <h1>College Bus</h1>
    <p>Transport Delay &amp; Route Feedback System</p>
</div>

<form class="login-card" action="loginInfo" method="post">
    <h2>Sign in to your account</h2>

    <label for="email">Gmail</label>
    <input type="email" id="email" name="email" placeholder="you@gmail.com" required>

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="Password" required>

    <label for="type">Login as</label>
    <select id="type" name="type" required>
        <option value="student">Student</option>
        <option value="security">Security</option>
        <option value="admin">Admin</option>
    </select>

    <button type="submit">Login</button>

    <p class="register-text">New student? <a href="studentRegister.jsp">Create an account</a></p>
</form>

<%
    String msg = (String) session.getAttribute("StudentRegistermessage");
    String err = (String) session.getAttribute("StudentRegistererror");
    session.removeAttribute("StudentRegistermessage");
    session.removeAttribute("StudentRegistererror");
%>

<% if (msg != null) { %>
    <script>alert("<%= msg %>");</script>
<% } %>
<% if (err != null) { %>
    <script>alert("<%= err %>");</script>
<% } %>

<%
    String loginErr = (String) session.getAttribute("loginError");
    session.removeAttribute("loginError");
%>

<% if (loginErr != null) { %>
<div class="overlay">
    <div class="error-box">
        <div class="icon">⚠️</div>
        <p><%= loginErr %></p>
        <a href="login.jsp">Try again</a>
    </div>
</div>
<% } %>

</body>
</html>