package com.example;

import java.sql.*;
import java.util.Scanner;

public class QuizJDBC {

    // DB CONNECTION
    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/quizdb",
                "root",
                "0707"
        );
    }

    static int addStudent(String name, String email) throws Exception {
        Connection con = getConnection();
        String sql = "INSERT INTO student(name,email) VALUES(?,?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        rs.next();
        return rs.getInt(1);
    }

    static ResultSet getQuestions() throws Exception {
        Connection con = getConnection();
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM question");
    }

    // SAVE RESULT
    static void saveResult(int studentId, int score, int total) throws Exception {
        Connection con = getConnection();
        String sql = "INSERT INTO result(student_id,score,total_questions) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, studentId);
        ps.setInt(2, score);
        ps.setInt(3, total);
        ps.executeUpdate();
    }

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            int studentId = addStudent(name, email);

            ResultSet rs = getQuestions();
            int score = 0;
            int total = 0;

            while (rs.next()) {
                total++;
                System.out.println("\nQ" + total + ": " + rs.getString("question"));
                System.out.println("A. " + rs.getString("option_a"));
                System.out.println("B. " + rs.getString("option_b"));
                System.out.println("C. " + rs.getString("option_c"));
                System.out.println("D. " + rs.getString("option_d"));

                System.out.print("Your Answer: ");
                char ans = sc.next().toUpperCase().charAt(0);

                if (ans == rs.getString("correct_option").charAt(0)) {
                    score++;
                }
            }

            saveResult(studentId, score, total);

            System.out.println("\n===== RESULT =====");
            System.out.println("Score: " + score + "/" + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
