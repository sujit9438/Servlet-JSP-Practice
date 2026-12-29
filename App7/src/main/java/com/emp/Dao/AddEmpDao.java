package com.emp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.Bean.EmpBean;

public class AddEmpDao 
{
	public int insertData(EmpBean eb)
	{
		int rowCount=0;
		
		try
		{
			Connection con=DbConnect.getConn();
			
			 PreparedStatement pstmt=con.prepareStatement("INSERT INTO EMPLOYEE VALUES(?,?,?,?,?)");
			 
			 pstmt.setString(1, eb.getEmpId());
			 pstmt.setString(2, eb.getEmpFName());
			 pstmt.setString(3, eb.getEmpLName());
			 pstmt.setInt(4, eb.getEmpSalary());
			 pstmt.setString(5, eb.getEmpAddress());
			 
			rowCount= pstmt.executeUpdate();
			 
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
