package com.example;

import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/student_management";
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

    public static void addStudent() {
        try {
            System.out.print("Enter Name: ");
            String name = sc.next();
            System.out.print("Enter Email: ");
            String email = sc.next();
            System.out.print("Enter Course: ");
            String course = sc.next();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            String sql = "INSERT INTO students(name, email, course, age) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setInt(4, age);

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewStudents() {
        try {
            String sql = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID  Name  Email  Course  Age");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                                rs.getString("name") + "   " +
                                rs.getString("email") + "   " +
                                rs.getString("course") + "   " +
                                rs.getInt("age")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Course: ");
            String course = sc.next();

            String sql = "UPDATE students SET course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, course);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Student Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Student Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        connect();

        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid Choice");
            }

        } while (choice != 5);
    }
}
