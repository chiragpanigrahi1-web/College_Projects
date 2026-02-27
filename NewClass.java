package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class NewClass 
{
	public static final String url = "jdbc:mysql://localhost:3306/student_db";
	public static final String uName ="root";
	public static final String pwd = "0707";
	
	public static void main(String[] args) throws Exception
	{
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url,uName,pwd);
		Statement s = con.createStatement();
		String q ="create table college(cid int,sname varchar(20),cemail varchar(20))";
		s.executeUpdate(q);
		System.out.println("connection established");
		
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
