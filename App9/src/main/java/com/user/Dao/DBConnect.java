package com.user.Dao;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;

public class DBConnect 
{
	public static Connection getConn()
	{
		Connection con=null;
		try
		{
			Class.forName(DBInfo.driver);
			con=DriverManager.getConnection(DBInfo.DBurl, DBInfo.uname, DBInfo.pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
}
