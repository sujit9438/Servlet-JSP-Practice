<%@page import="com.user.Bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<h1>
	<%
		UserBean ub =(UserBean)application.getAttribute("userBean");
		out.println("welcome : "+ub.getFirstName()+"!!!<br><br>");
	
	
	%>
	<a href="view"> View Profile</a><br><br>
	<a href="Logout">Logout</a>
	</h1>>
</body>
</html>