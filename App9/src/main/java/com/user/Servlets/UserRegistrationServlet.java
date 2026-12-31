package com.user.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.user.Bean.UserBean;
import com.user.Dao.UserRegistrationDao;

@WebServlet("/Reg")
public class UserRegistrationServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		UserBean obj= new UserBean();
		obj.setUserName(req.getParameter("name"));
		obj.setPwd(req.getParameter("password"));
		obj.setFirstName(req.getParameter("fname"));
		obj.setLastName(req.getParameter("lname"));
		obj.setMailId(req.getParameter("id"));
		obj.setPhone(req.getParameter("phone"));
		
		int rowCount= new UserRegistrationDao().insetData(obj);
		if(rowCount==0)
		{
			throw new RuntimeException("Registration Unsuccessfull");
		}else
		{
			req.setAttribute("msg", "User Registered Successful");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		}
	}
}
