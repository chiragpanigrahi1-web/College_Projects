package com.example;

import java.sql.*;

public class CustomerBillJDBC {

    public static void main(String[] args) {

        int customerId = 1;

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/customerdb?useSSL=false&serverTimezone=UTC",
                    "root",
                    "0707"
            );

            // Call stored procedure
            CallableStatement cs =
                    con.prepareCall("{ CALL calculate_bill(?, ?) }");

            cs.setInt(1, customerId);                 // IN parameter
            cs.registerOutParameter(2, Types.DECIMAL); // OUT parameter

            cs.execute();

            double bill = cs.getDouble(2);

            System.out.println("Customer ID   : " + customerId);
            System.out.println("Total Bill ₹  : " + bill);

            cs.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
