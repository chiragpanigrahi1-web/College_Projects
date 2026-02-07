package com.example;

import java.sql.*;
import java.util.Scanner;

public class ElectricBillManagementSystem {

    static final String URL = "jdbc:mysql://localhost:3306/electric_bill_management";
    static final String USER = "root";
    static final String PASSWORD = "0707";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static double calculateBill(int units) {
        double bill = 0;

        if (units <= 100)
            bill = units * 1.5;
        else if (units <= 300)
            bill = (100 * 1.5) + ((units - 100) * 2.5);
        else
            bill = (100 * 1.5) + (200 * 2.5) + ((units - 300) * 4.0);

        return bill;
    }

    public static void addConsumer() {
        try {
            System.out.print("Enter Name: ");
            String name = sc.next();
            System.out.print("Enter Email: ");
            String email = sc.next();
            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();

            double bill = calculateBill(units);

            String sql = "INSERT INTO consumers(name, email, units, bill_amount) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, units);
            ps.setDouble(4, bill);

            ps.executeUpdate();
            System.out.println("Consumer Added | Bill Amount: " + bill);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewConsumers() {
        try {
            String sql = "SELECT * FROM consumers";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nNo  Name  Email  Units  Bill");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("consumer_no") + "   " +
                                rs.getString("name") + "   " +
                                rs.getString("email") + "   " +
                                rs.getInt("units") + "   " +
                                rs.getDouble("bill_amount")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateUnits() {
        try {
            System.out.print("Enter Consumer No: ");
            int no = sc.nextInt();
            System.out.print("Enter New Units: ");
            int units = sc.nextInt();

            double bill = calculateBill(units);

            String sql = "UPDATE consumers SET units=?, bill_amount=? WHERE consumer_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, units);
            ps.setDouble(2, bill);
            ps.setInt(3, no);

            ps.executeUpdate();
            System.out.println("Bill Updated | New Amount: " + bill);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteConsumer() {
        try {
            System.out.print("Enter Consumer No: ");
            int no = sc.nextInt();

            String sql = "DELETE FROM consumers WHERE consumer_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, no);

            ps.executeUpdate();
            System.out.println("Consumer Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        connect();
        int choice;

        do {
            System.out.println("\n===== ELECTRIC BILL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Consumer");
            System.out.println("2. View Consumers");
            System.out.println("3. Update Units");
            System.out.println("4. Delete Consumer");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addConsumer(); break;
                case 2: viewConsumers(); break;
                case 3: updateUnits(); break;
                case 4: deleteConsumer(); break;
                case 5: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice");
            }

        } while (choice != 5);
    }
}
