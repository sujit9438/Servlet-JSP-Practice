package com.pro.Servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pro.Bean.ProBean;
import com.product.Dao.ViewProDao;

@WebServlet("/view")
public class ViewProServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		ArrayList<ProBean> al=new ViewProDao().retriveData();
		req.setAttribute("vd", al);
		req.getRequestDispatcher("View.jsp").forward(req, resp);
	}
}
