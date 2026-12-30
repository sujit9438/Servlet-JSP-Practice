package com.product.Dao;


import java.sql.Connection;
import java.sql.PreparedStatement;

import com.pro.Bean.ProBean;

public class AddProDao 
{
	public int insertProduct(ProBean pb)
	{
		int rowCount=0;
		try
		{
			Connection con=DBConnect.getConn();
			 PreparedStatement pstmt=con.prepareStatement("INSERT INTO PRODUCT VALUES(?,?,?,?,?)");
			 
			 pstmt.setString(1, pb.getPcode());
			 pstmt.setString(2, pb.getPname());
			 pstmt.setString(3, pb.getpCompany());
			 pstmt.setString(4, pb.getPrice());
			 pstmt.setString(5, pb.getQty());
			 
			 rowCount=pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
