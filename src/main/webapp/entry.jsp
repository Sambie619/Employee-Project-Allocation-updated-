<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
if (session.getAttribute("user") == null) {
	response.sendRedirect("login.jsp");
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="css/style.css">
<title>Project Allocation</title>
</head>
<body>
	<div class="nav">
		<a href="GenerateReport">Reports</a>|<a href="Logout">Logout</a>
	</div>
	<div class="container">
		<form action="SaveData" method="post">
			Employee: <select name="empId">
				<c:forEach var="e" items="${employees}">
					<option value="${e.id}">${e.name}</option>
				</c:forEach>
			</select> <br>
			<br> Project: <select name="projId">
				<c:forEach var="p" items="${projects}">
					<option value="${p.id}">${p.name}</option>
				</c:forEach>
			</select> <br>
			<br> Hours: <input type="number" name="hours" /> <br>
			<br> <input type="submit" />
		</form>
	</div>
</body>
</html>