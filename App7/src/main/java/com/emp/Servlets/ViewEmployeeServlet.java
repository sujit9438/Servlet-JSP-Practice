package com.emp.Servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.Dao.ViewEmpDao;
@WebServlet("/view")
public class ViewEmployeeServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
			ArrayList<EmpBean> i=new ViewEmpDao().retriveData();
			req.setAttribute("sv", i);
			req.getRequestDispatcher("ViewEmployee.jsp").forward(req, resp);
	}
}
