package com.example;

import java.sql.*;

public class Callableex 
{
    public static void main(String[] args) 
    {
        try 
        {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db", "root", "0707");

            CallableStatement cs = con.prepareCall("call getProduct(?)");
            cs.setInt(1, 103);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) 
            {
                System.out.println(rs.getInt("pno") + " " +
                                   rs.getString("pname") + " " +
                                   rs.getInt("price"));
            }
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }
    }
}
