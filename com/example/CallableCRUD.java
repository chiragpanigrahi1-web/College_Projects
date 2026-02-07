package com.example;

import java.sql.*;
import java.util.Scanner;

public class CallableCRUD {
    // Database credentials
    static final String URL = "jdbc:mysql://localhost:3306/callablecrud";
    static final String USER = "root";
    static final String PASS = "0707";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n--- JDBC STORED PROCEDURE MENU ---");
                System.out.println("1. Insert User");
                System.out.println("2. View User by ID");
                System.out.println("3. Update User Email");
                System.out.println("4. Delete User");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1: // INSERT
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        CallableStatement cstmtIns = conn.prepareCall("{call insertUser(?, ?)}");
                        cstmtIns.setString(1, name);
                        cstmtIns.setString(2, email);
                        cstmtIns.execute();
                        System.out.println("User inserted successfully!");
                        break;

                    case 2: // SELECT
                        System.out.print("Enter User ID: ");
                        int idSel = sc.nextInt();
                        CallableStatement cstmtSel = conn.prepareCall("{call getUser(?)}");
                        cstmtSel.setInt(1, idSel);
                        ResultSet rs = cstmtSel.executeQuery();
                        if (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Email: " + rs.getString("email"));
                        } else {
                            System.out.println("User not found.");
                        }
                        break;

                    case 3: // UPDATE
                        System.out.print("Enter User ID to update: ");
                        int idUpd = sc.nextInt();
                        System.out.print("Enter New Email: ");
                        String newEmail = sc.next();
                        CallableStatement cstmtUpd = conn.prepareCall("{call updateUser(?, ?)}");
                        cstmtUpd.setInt(1, idUpd);
                        cstmtUpd.setString(2, newEmail);
                        cstmtUpd.executeUpdate();
                        System.out.println("User updated.");
                        break;

                    case 4: // DELETE
                        System.out.print("Enter User ID to delete: ");
                        int idDel = sc.nextInt();
                        CallableStatement cstmtDel = conn.prepareCall("{call deleteUser(?)}");
                        cstmtDel.setInt(1, idDel);
                        cstmtDel.execute();
                        System.out.println("User deleted.");
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}