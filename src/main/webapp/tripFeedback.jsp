<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.college.dao.BusDao, com.college.model.Bus" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Record Bus Arrival</title>
<link rel="stylesheet" href="style/form.css">
</head>
<body class="has-topbar">

<div class="topbar">
    <div class="title">🚌 College Bus - Security</div>
    <div class="right">
        <span class="welcome">Welcome, ${sessionScope.security_name}</span>
        <form action="logout" method="post">
            <button type="submit">Logout</button>
        </form>
    </div>
</div>

<%
    List<Bus> buses = new BusDao().getAllBusIds();
%>

<form class="form-card narrow" action="tripInfo" method="post">
    <h2>🕒 Record Bus Arrival</h2>
    <p class="subtitle">Select the bus and enter the time it arrived today.</p>

    <label for="busId">Bus</label>
    <select name="busId" id="busId" required>
        <option value="">-- Select bus --</option>
        <% for (Bus b : buses) { %>
            <option value="<%= b.getBus_id() %>"><%= b.getBus_id() %> - <%= b.getBus_number() %></option>
        <% } %>
    </select>

    <label for="arrival_time">Actual Arrival Time</label>
    <input type="time" id="arrival_time" name="arrival_time" required>

    <button type="submit">Save Arrival</button>
</form>

</body>
</html>