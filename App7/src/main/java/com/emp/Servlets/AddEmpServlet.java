package com.emp.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.Bean.EmpBean;
import com.emp.Dao.AddEmpDao;
@WebServlet("/aes")
public class AddEmpServlet extends HttpServlet
{
	@Override
	 protected void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException, IOException
	 {
		 EmpBean bean= new EmpBean();
		 
		 bean.setEmpId(req.getParameter("id"));
		 bean.setEmpFName(req.getParameter("fname"));
		 bean.setEmpLName(req.getParameter("lname"));
		 bean.setEmpSalary(Integer.parseInt(req.getParameter("sal")));
		 bean.setEmpAddress(req.getParameter("add"));
		 
		AddEmpDao obj= new AddEmpDao();
		
		int rowCount=obj.insertData(bean);
		 
		 if(rowCount==0)
		 {
			 throw new RuntimeException("Data Not Inserted");
		 }
		 else
		 {
			 req.setAttribute("msg", "Employee record inserted");
			 req.getRequestDispatcher("AddEmp.jsp").forward(req, res);
		 }
	 }
}
