<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Add Security</title>
<link rel="stylesheet" href="style/form.css">
<style>
    /* this form has only 4 fields, so use a narrower card */
    .form-card { max-width: 440px; }
</style>
</head>
<body>

<form class="form-card" action="securityInfo" method="post">
    <h2>🛡️ Add New Security</h2>
    <p class="subtitle">Create an account for a security staff member.</p>

    <label for="id">Security ID</label>
    <input type="text" id="id" name="id" placeholder="e.g. 1" required>

    <label for="name">Security Name</label>
    <input type="text" id="name" name="name" placeholder="Full name" required>

    <label for="gmail">Gmail</label>
    <input type="email" id="gmail" name="gmail" placeholder="security@gmail.com" required>

    <label for="password">Password</label>
    <input type="password" id="password" name="password" placeholder="Password" required>

    <button type="submit">Add Security</button>
    <a class="back-link" href="admin.jsp">&larr; Back to dashboard</a>
</form>

</body>
</html>