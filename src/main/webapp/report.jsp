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
<title>Allocation Report</title>
</head>
<body>
	<div class="nav">
		<a href="LoadForm">Back</a> | <a href="Logout">Logout</a>
	</div>
	<div class="container">
		<table border="1">
			<tr>
				<th>Id</th>
				<th>Employee</th>
				<th>Project</th>
				<th>Hours</th>
			</tr>
			<c:choose>
				<c:when test="${not empty reportData}">
					<c:forEach var="a" items="${reportData}">
						<tr>
							<td>${a.id}</td>
							<td>${a.empName}</td>
							<td>${a.projName}</td>
							<td>${a.hours}</td>
						</tr>
					</c:forEach>
				</c:when>
				<c:otherwise>
					<tr>
						<td colspan="4">No data found</td>
					</tr>
				</c:otherwise>
			</c:choose>
		</table>
		<br> <a href="LoadForm">Back</a>
	</div>
</body>
</html>