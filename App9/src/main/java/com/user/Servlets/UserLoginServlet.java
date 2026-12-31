package com.user.Servlets;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.Dao.UserLoginDAO;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		UserBean ub=new UserLoginDAO().checkLogin(req.getParameter("uname"), req.getParameter("pwd"));
		
		if(ub==null)
		{
			req.setAttribute("msg", "Invalid Login Credintials!!!");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		}
		else
		{
			ServletContext context =req.getServletContext();
			context.setAttribute("userBean", ub);
			Cookie ck= new Cookie("userCookie", ub.getFirstName());
			resp.addCookie(ck);
			req.getRequestDispatcher("Home.jsp").forward(req, resp);
		}
		
	}
}
