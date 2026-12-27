package LabTask;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/ls")
public class LabTask2 extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		String name=req.getParameter("name");
		String age=req.getParameter("age");
		String email=req.getParameter("email");
		String gender=req.getParameter("gender");
		String course=req.getParameter("course");
		String mode=req.getParameter("mode");
		String city=req.getParameter("city");
		
		res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        
        out.println("<html><body><center>");
        out.println("<h2>Student Details</h2>");
        out.println("<p><b>Name:</b> " + name + "</p>");
        out.println("<p><b>Age:</b> " + age + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Gender:</b> " + gender + "</p>");
        out.println("<p><b>Course:</b> " + course + "</p>");
        out.println("<p><b>Study Mode:</b> " + mode + "</p>");
        out.println("<p><b>City:</b> " + city + "</p>");
        out.println("<footer>Data Displayed Successfully</footer>");
        out.println("</center></body></html>");
		
	}

}
