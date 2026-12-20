package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/fs")
public class FirstServlet  extends GenericServlet
{

	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException 
	{
		
		PrintWriter pw=arg1.getWriter();
		arg1.setContentType("text/html");
	
		String name=arg0.getParameter("uname");
		String mail=arg0.getParameter("umail");
		
		pw.println("<center><h1>");
		pw.println("<u>User Data<br><br>");
		pw.println("<br><br>UserName :"+name);
		pw.println("<br><br>UserMail :"+mail);
		
		
		
//		System.out.println("UserName :"+name);
//		System.out.println("mail :"+mail);
	}
	
}
