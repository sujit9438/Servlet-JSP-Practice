package com.pro.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pro.Bean.ProBean;
import com.product.Dao.AddProDao;

@WebServlet("/pd")
public class AddProServelt extends HttpServlet
{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
{
	ProBean pb = new ProBean();
	pb.setPcode(req.getParameter("pc"));
	pb.setPname(req.getParameter("pn"));
	pb.setpCompany(req.getParameter("com"));
	pb.setPrice(req.getParameter("price"));
	pb.setQty(req.getParameter("qty"));
	
	int rowCount= new AddProDao().insertProduct(pb);
	
	if(rowCount==0)
	{
		throw new RuntimeException("Product Data Not Inserted");
	}
	else
	{
		req.setAttribute("pd", "Product data Inserted Sucessfully");
		req.getRequestDispatcher("Pro.jsp").forward(req, resp);
	}
}
}
