package com.example;

import java.sql.*;

public class business
{
    public static void main(String[] args)
    {

        String url = "jdbc:mysql://localhost:3306/business";
        String username = "root";
        String password = "0707";

        String query =
                "SELECT c.customer_name, p.product_name, COUNT(o.order_id) AS no_of_orders " +
                        "FROM customer c " +
                            "JOIN orders o ON c.customer_id = o.customer_id " +
                        "JOIN product p ON o.product_id = p.product_id " +
                        "GROUP BY c.customer_name, p.product_name";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            System.out.println("Customer Name | Product Name | No of Orders");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getString("customer_name") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getInt("no_of_orders")
                );
            }
            con.close();

        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }
}
