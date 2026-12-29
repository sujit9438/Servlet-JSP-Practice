
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.emp.Bean.*" %>
<%@ page import="java.util.Iterator" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Details</title>
</head>
<body>

    <center>
        <h1>Employee Details</h1>

        <%
            ArrayList<EmpBean> v =
                (ArrayList<EmpBean>) request.getAttribute("sv");

            if (v == null || v.size() == 0) {
                out.println("Employee Data Not Found!!!");
            }
            else {
                Iterator<EmpBean> i = v.iterator();

                while (i.hasNext()) {
                    EmpBean eb = i.next();

                    out.println(
                        eb.getEmpId() + "  " +
                        eb.getEmpFName() + "  " +
                        eb.getEmpLName() + "  " +
                        eb.getEmpSalary() + "  " +
                        eb.getEmpAddress() +
                        "<br><br>"
                    );
                }
            }
        %>

        <jsp:include page="index.html" />


</body>
</html>
