package FirstLabServlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/lt")
public class FirstTask extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		String name =req.getParameter("name");
		String age=req.getParameter("age");
		String mobile =req.getParameter("mobile");
		String email=req.getParameter("email");
		String dept=req.getParameter("dept");
		String sal=req.getParameter("sal");
		String city=req.getParameter("city");
		String desg=req.getParameter("desg");
		String exp=req.getParameter("exp");
		String date=req.getParameter("date");
		
		pw.println("<br>Name-"+name);
		pw.println("<br>Age-"+age);
		pw.println("<br>Mobile-"+mobile);
		pw.println("<br>Email-"+email);
		pw.println("<br>Department-"+dept);
		pw.println("<br>Salary-"+sal);
		pw.println("<br>City-"+city);
		pw.println("<br>Designation-"+desg);
		pw.println("<br>Experience-"+exp);
		pw.println("<br>Joining Date-"+date);
		
	}
	
}
