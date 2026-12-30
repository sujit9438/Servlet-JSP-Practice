package com.product.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.pro.Bean.ProBean;



public class ViewProDao 
{
public ArrayList<ProBean> pl=new ArrayList();
	
	public ArrayList<ProBean> retriveData()
	{
		try
		{
			Connection con= DBConnect.getConn();
			
			PreparedStatement pstmt=con.prepareStatement("SELECT * FROM PRODUCT");
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next())
			{
				ProBean eb= new ProBean();
				eb.setPcode(rs.getString(1));
				eb.setPname(rs.getString(2));
				eb.setpCompany(rs.getString(3));
				eb.setPrice(rs.getString(4));
				eb.setQty(rs.getString(5));
				
				pl.add(eb);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return pl;
	}
}
