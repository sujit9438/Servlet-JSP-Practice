package com.user.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class AddUsersDao 
{
	public int dataInsert(UserBean ub)
	{
		int rowCount=0;
		try
		{
			Connection con=DBConnect.getConn();
			
			PreparedStatement pstmt=con.prepareStatement("INSERT INTO USERS VALUES(?,?,?,?)");
			
			pstmt.setInt(1, ub.getuId());
			pstmt.setString(2, ub.getName());
			pstmt.setString(3, ub.getEmail());
			pstmt.setString(4, ub.getPhoneNo());
			
			rowCount=pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		 
		return rowCount;
	}
}
