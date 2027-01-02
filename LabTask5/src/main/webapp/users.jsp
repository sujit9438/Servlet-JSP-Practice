<%@page import="com.user.Dao.AddUsersDao"%>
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

<%
	UserBean ub= new UserBean();

ub.setuId(Integer.parseInt(request.getParameter("id")));
ub.setName(request.getParameter("name"));
ub.setEmail(request.getParameter("email"));
ub.setPhoneNo(request.getParameter("no"));

int rowCount=new AddUsersDao().dataInsert(ub);
if(rowCount==0)
{
	out.println("Registraction Not Inserted in data");
}
out.println("<h1> Registraction Successful </h1>");
out.println("<p> Welcome , "+ub.getName()+"!</p>");
out.println("<a href='index.html'><button type='button'>Go to Home</button></a>");


%>

</center>
</body>
</html>