<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%>

<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body class="login-page">

<div class="login-container">
    <h2 style="text-align: center;">Login</h2>

    <form action="Login" method="post">

        <label>UserName:</label>
        <input type="text" name="username" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <input type="submit" value="Login">

    </form>

    <!-- success message -->
    <p style="color:green; text-align:center;">
        <%= request.getParameter("msg") != null ? "Registration successful! Please login." : "" %>
    </p>

    <!-- error -->
    <p style="color:red; text-align:center;">
        ${error}
    </p>

    <p style="text-align:center;">
        Don't have an account? <a href="register.jsp">Register</a>
    </p>

</div>

</body>
</html>