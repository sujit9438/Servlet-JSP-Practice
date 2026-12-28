package InterestServlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/is")
public class InterestServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		 
		String name=req.getParameter("name");
		int pa=Integer.parseInt(req.getParameter("amount"));
		int ir=Integer.parseInt(req.getParameter("ir"));
		int tp=Integer.parseInt(req.getParameter("tp"));
		
		int si=(pa*ir*tp)/100;
		
		pw.println("<center><h1>");
		pw.println("Interest Details<br><br>");
		pw.println("Customer Name : "+name+"<br><br>");
		pw.println("Simple Interest: "+si+"<br><br>");
		pw.println("</h1></center>");
		
		
	}

}
