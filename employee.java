package com.example;

import java.sql.*;
import java.util.Scanner;

public class employee 
{
    public static void main(String[] args) throws Exception 
    {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/CRUD", "root", "0707");

        Scanner sc = new Scanner(System.in);
        int choice;

        do 
        {
            System.out.println("Choose");
            System.out.println("1. Insert");
            System.out.println("2. Select");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1: 
                    PreparedStatement insert = con.prepareStatement(
                            "INSERT INTO student(id, name) VALUES(?,?)");
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    insert.setInt(1, id);
                    insert.setString(2, name);
                    insert.executeUpdate();
                    System.out.println("Inserted Successfully!");
                    break;
                case 2:
                    PreparedStatement select = con.prepareStatement(
                            "SELECT * FROM student");
                    ResultSet rs = select.executeQuery();
                    System.out.println("\n---- Student Records ----");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + "  " + rs.getString("name"));
                    }
                    break;
                case 3: 
                    PreparedStatement update = con.prepareStatement(
                            "UPDATE student SET name=? WHERE id=?");
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Name: ");
                    String newName = sc.next();
                    update.setString(1, newName);
                    update.setInt(2, uid);
                    int rows = update.executeUpdate();
                    if (rows > 0)
                        System.out.println("Updated Successfully!");
                    else
                        System.out.println("Record Not Found!");
                    break;
                case 4: 
                    PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM student WHERE id=?");
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    delete.setInt(1, did);
                    int deleted = delete.executeUpdate();
                    if (deleted > 0)
                        System.out.println("Deleted Successfully!");
                    else
                        System.out.println("Record Not Found!");
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);

        con.close();
        sc.close();
    }
}
