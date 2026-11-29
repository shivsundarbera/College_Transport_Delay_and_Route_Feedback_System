<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Admin</title>
<link rel="stylesheet" href="style/admin.css">
</head>
<body>

<div class="topbar">
    <div class="title">🚌 College Bus - Admin</div>
    <div class="right">
        <span class="welcome">Welcome, ${sessionScope.admin_name}</span>
        <form action="logout" method="post">
            <button type="submit">Logout</button>
        </form>
    </div>
</div>

<div class="container">
    <h2>Admin Dashboard</h2>
    <p class="subtitle">Manage buses, security staff and reports.</p>

    <div class="cards">
        <div class="card">
            <div class="icon">🚍</div>
            <h3>Add New Bus</h3>
            <p>Register a bus with its route and scheduled time.</p>
            <a href="busRegister.jsp">Add Bus</a>
        </div>

        <div class="card">
            <div class="icon">🛡️</div>
            <h3>Add New Security</h3>
            <p>Create an account for a security staff member.</p>
            <a href="securityRegister.jsp">Add Security</a>
        </div>

        <div class="card report">
            <div class="icon">📄</div>
            <h3>Weekly Report</h3>
            <p>Download the 5-day delay report as a PDF.</p>
            <form action="report" method="get">
                <button type="submit">Get Report</button>
            </form>
        </div>
    </div>
</div>

<%
    String[][] keys = {
        {"message", "error"},
        {"BusAddmessage", "BusAdderror"}
    };
    for (String[] pair : keys) {
        String m = (String) session.getAttribute(pair[0]);
        String e = (String) session.getAttribute(pair[1]);
        session.removeAttribute(pair[0]);
        session.removeAttribute(pair[1]);
        if (m != null) { %><script>alert("<%= m %>");</script><% }
        if (e != null) { %><script>alert("<%= e %>");</script><% }
    }
%>

</body>
</html>