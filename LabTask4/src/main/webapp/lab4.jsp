<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String name=request.getParameter("name");
String age=request.getParameter("age");
String mobile=request.getParameter("mobile");
String email=request.getParameter("email");
String depart=request.getParameter("depart");
String salary=request.getParameter("sal");
String city=request.getParameter("city");
String desg=request.getParameter("desg");
String exp=request.getParameter("exp");
String date=request.getParameter("date");


out.println("<center>");
out.println("<h1> Person Details </h1>");
out.println("Name : "+name+"<br>");
out.println("Age : "+age+"<br>");
out.println("Mobile : "+mobile+"<br>");
out.println("Email : "+email+"<br>");
out.println("Department : "+depart+"<br>");
out.println("Salary : "+salary+"<br>");
out.println("City : "+city+"<br>");
out.println("Designation : "+desg+"<br>");
out.println("Experience : "+exp+"<br>");
out.println("Joining Date : "+date+"<br>");
out.println("</center>");






%>>
</body>
</html>