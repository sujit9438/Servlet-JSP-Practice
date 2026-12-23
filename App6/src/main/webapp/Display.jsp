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
		String name =request.getParameter("name");
		String pId =request.getParameter("pid");
		String price =request.getParameter("price");
		String pq =request.getParameter("pq");
		
		out.println("<center><h1>");
		out.println("Product Name :"+name+"<br><br>");
		out.println("Product Id :"+pId+"<br><br>");
		out.println("Product Price :"+price+"<br><br>");
		out.println("Product Quantity :"+pq+"<br><br>");
		out.println();
	%>
</body>
</html>