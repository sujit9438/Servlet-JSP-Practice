package com.user.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Logout")
public class LogoutServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Cookie [] arr=req.getCookies();
		
		if(arr==null)
		{
			req.setAttribute("msg", "user Sesssion Expire!!");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		}
		else
		{
			req.getServletContext().removeAttribute("userBean");
			arr[0].setMaxAge(0);
			resp.addCookie(arr[0]);
			req.setAttribute("msg", "User Log Out Successful");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		}
	}
}
