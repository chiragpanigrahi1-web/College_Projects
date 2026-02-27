package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CRUDEx 
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/CRUD", "root", "0707");

        // Insert
        PreparedStatement insert = con.prepareStatement(
                "INSERT INTO student VALUES(?,?)");
        insert.setInt(1, 1);
        insert.setString(2, "Rahul");
        insert.executeUpdate();
        System.out.println("Inserted");

        // Select
        PreparedStatement select = con.prepareStatement(
                "SELECT * FROM student");
        ResultSet rs = select.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name"));
        }

        // Update
        PreparedStatement update = con.prepareStatement(
                "UPDATE student SET name=? WHERE id=?");
        update.setString(1, "Amit");
        update.setInt(2, 1);
        update.executeUpdate();
        System.out.println("Updated");

        // Delete
        PreparedStatement delete = con.prepareStatement(
                "DELETE FROM student WHERE id=?");
        delete.setInt(1, 1);
        delete.executeUpdate();
        System.out.println("Deleted");

        // Close
        insert.close();
        select.close();
        update.close();
        delete.close();
        con.close();
    }
}
