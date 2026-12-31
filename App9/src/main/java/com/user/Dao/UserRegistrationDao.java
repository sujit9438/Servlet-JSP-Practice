package com.user.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class UserRegistrationDao 
{
	public int insetData(UserBean ub)
	{
		int rowCount=0;
		try
		{
			Connection con=DBConnect.getConn();
			PreparedStatement pstmt=con.prepareStatement("INSERT INTO REGISTRATION VALUES(?,?,?,?,?,?)");
			
			pstmt.setString(1, ub.getUserName());
			pstmt.setString(2, ub.getPwd());
			pstmt.setString(3, ub.getFirstName());
			pstmt.setString(4, ub.getLastName());
			pstmt.setString(5, ub.getMailId());
			pstmt.setString(6, ub.getPhone());
			
			rowCount=pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
