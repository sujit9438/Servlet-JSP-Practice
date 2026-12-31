package com.user.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class UpdateProfileDAO 
{
	public int updateData(UserBean ub)
	{
		int rowCount=0;
		try
		{
			Connection con=DBConnect.getConn();
			PreparedStatement pstmt=con.prepareStatement("UPDATE REGISTRATION SET FIRSTNAME=? , LASTNAME=? , MAILID=? ,PHONE=? WHERE USERNAME=?");
			
			
			pstmt.setString(1, ub.getFirstName());
			pstmt.setString(2, ub.getLastName());
			pstmt.setString(3, ub.getMailId());
			pstmt.setString(4, ub.getPhone());
			pstmt.setString(5, ub.getUserName());
			
			rowCount=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
