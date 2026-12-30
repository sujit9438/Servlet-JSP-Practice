<%@ page import="java.util.*" %>
<%@ page import="com.pro.Bean.*" %>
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
ArrayList<ProBean> data =(ArrayList<ProBean>)request.getAttribute("vd");
 if(data.size()==0)
 {
	 out.println("No Product Data");
 }
 else
 {
	 Iterator<ProBean> i=data.iterator();
	 
	 while(i.hasNext())
	 {
		 ProBean pb =i.next();
		 out.println(pb.getPcode()+"  "+pb.getPname()+"  "+pb.getpCompany()+"  "+pb.getPrice()+"  "+pb.getQty()+"<br><br>");
	 }
 }


%>
 <jsp:include page="index2.html" />

</h1>
</body>
</html>