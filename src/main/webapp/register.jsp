<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>

<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Register</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body class="login-page">

<div class="login-container">
    <h2 style="text-align: center;">Register</h2>

    <form action="Register" method="post">

        <label>UserName:</label>
        <input type="text" name="username" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <input type="submit" value="Register">

    </form>

    <p style="color:red; text-align:center;">
        ${error}
    </p>

    <p style="text-align:center;">
        Already have an account? <a href="login.jsp">Login</a>
    </p>

</div>

</body>
</html>