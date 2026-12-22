package Servalet5;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/fs")
public class Servalet5 extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
			String val=req.getParameter("choice");
			if(val.equals("Get Factorial"))
			{
				req.getRequestDispatcher("ms").forward(req, res);
			}
			else
			{
				req.getRequestDispatcher("es").forward(req, res);
			}
	}

}
