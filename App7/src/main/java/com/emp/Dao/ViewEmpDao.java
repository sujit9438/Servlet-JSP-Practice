package com.emp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.Bean.EmpBean;

public class ViewEmpDao 
{
	public ArrayList<EmpBean> al=new ArrayList();
	
	public ArrayList<EmpBean> retriveData()
	{
		try
		{
			Connection con= DbConnect.getConn();
			
			PreparedStatement pstmt=con.prepareStatement("SELECT * FROM EMPLOYEE");
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next())
			{
				EmpBean eb= new EmpBean();
				eb.setEmpId(rs.getString(1));
				eb.setEmpFName(rs.getString(2));
				eb.setEmpLName(rs.getString(3));
				eb.setEmpSalary(rs.getInt(4));
				eb.setEmpAddress(rs.getString(5));
				
				al.add(eb);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}
}
