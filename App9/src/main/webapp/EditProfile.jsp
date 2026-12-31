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
		%>
		<form action="update" method="post">
			FirstName <input type="text" name="ufname" value="<%=ub.getFirstName() %>"><br><br>
			LastName <input type="text" name="ulname" value="<%=ub.getLastName() %>"><br><br>
			Mail-id <input type="text" name="umail" value="<%=ub.getMailId() %>"><br><br>
			Phone <input type="text" name="uphn" value="<%=ub.getPhone() %>"><br><br>
			<input type="submit" value="Update">
		</form>
	</h1>
</body>
</html>