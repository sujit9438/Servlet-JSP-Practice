package com.user.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.user.Bean.UserBean;

public class UserLoginDAO 
{
	public UserBean checkLogin(String name , String pwd)
	{
		UserBean ub=null;
		try
		{
			Connection con=DBConnect.getConn();
			PreparedStatement pstmt=con.prepareStatement("SELECT * FROM REGISTRATION WHERE USERNAME=? AND PASSWORD=?");
			
			pstmt.setString(1,name);
			pstmt.setString(2, pwd);
			
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				ub= new UserBean();
				
				ub.setUserName(rs.getString(1));
				ub.setPwd(rs.getString(2));
				ub.setFirstName(rs.getString(3));
				ub.setLastName(rs.getString(4));
				ub.setMailId(rs.getString(5));
				ub.setPhone(rs.getString(6));
				
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return ub;
	}
}
