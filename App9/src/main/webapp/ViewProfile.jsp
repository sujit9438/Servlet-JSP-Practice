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
			 String data=(String)request.getAttribute("fname");
			 UserBean ub=(UserBean)application.getAttribute("userBean");
			 
			 out.println("This session belongs to : "+data+"<br><br>");
			 out.println("<u>Profile Details</u><br><br>");
			 String pwd=ub.getPwd();
			 String cfpwd=pwd.charAt(0)+"*****"+pwd.charAt(pwd.length()-1);
			 out.println(ub.getUserName()+"<br>"+cfpwd+"<br>"+ub.getFirstName()+"<br> "+ub.getLastName()+"<br>"+ub.getMailId()+"<br>"+ub.getPhone()+"<br><br>");
		%>
		<a href="edit">Edit Profile</a><br><br>
		<a href="Logout">Logout</a>
	</h1>
</body>
</html>