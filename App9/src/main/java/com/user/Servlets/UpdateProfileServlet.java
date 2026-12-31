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
import com.user.Dao.UpdateProfileDAO;



@WebServlet("/update")
public class UpdateProfileServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Cookie [] arr=req.getCookies();
		String fname=null;
		if(arr==null)
		{
			req.setAttribute("msg", "user Sesssion Expire!!");
			req.getRequestDispatcher("Register.jsp").forward(req, resp);
		}
		else
		{
			ServletContext context=req.getServletContext();
			UserBean ub=(UserBean)context.getAttribute("userBean");
			
			ub.setFirstName(req.getParameter("ufname"));
			ub.setLastName(req.getParameter("ulname"));
			ub.setMailId(req.getParameter("umail"));
			ub.setPhone(req.getParameter("uphn"));
			
			int rowCount =new UpdateProfileDAO().updateData(ub);
			
				req.setAttribute("msg", "Profile Update Successfully");
			
			for(Cookie c: arr)
			{
				if("userCookie".equals(c.getName()))
				{
					fname=c.getValue();
				}
			}
			req.setAttribute("fname", fname);
			req.getRequestDispatcher("UpdateProfile.jsp").forward(req, resp);
		}
	}
		
}
