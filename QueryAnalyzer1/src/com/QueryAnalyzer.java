package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class QueryAnalyzer 
{
	public static void main(String args[])
	{
		ResultSet rs = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://@localhost:3333/account","root","1234");
			
			Statement stm = con.createStatement();
			
			if(stm.execute("select * from account"))
			{
				rs = stm.getResultSet();
				
				System.out.printf("%-10s %-20s %-10s%n", "ID", "Name", "Salary");
				System.out.println("------------------------------------------------");

				while(rs.next())
				{
				    System.out.printf("%-10d %-20s %-10.2f%n",
				        rs.getInt(1),
				        rs.getString(2),
				        rs.getFloat(3)
				    );
				}
			}
			else
			{
				int iRet = stm.getUpdateCount();

				System.out.printf("✔ %d record(s) affected successfully.%n", iRet);
			}
				
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
