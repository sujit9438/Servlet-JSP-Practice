package Servalet5;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/es")
public class Servlet2 extends  GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		int x =Integer.parseInt(req.getParameter("num"));
		if(x%2==0)
		{
			pw.println("<center><h1>");
			pw.println( x+" Is Even </h1>");
		}
		else
		{
			pw.println("<center><h1>");
			pw.println( x+" Is odd </h1>");
		}
	}
	

}
