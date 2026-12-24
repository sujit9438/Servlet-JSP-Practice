package Servalet;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class First extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
				String name=req.getParameter("name");
				int sub1=Integer.parseInt(req.getParameter("sub1"));
				int sub2=Integer.parseInt(req.getParameter("sub2"));
				int sub3=Integer.parseInt(req.getParameter("sub3"));
				
	}

}
