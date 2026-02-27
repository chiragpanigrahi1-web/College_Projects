package com.example.servlets;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/add")
public class ReqDisp1  extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String n1 = req.getParameter("num1");
        String n2 = req.getParameter("num2");

        if (n1 != null && n2 != null) {
            int sum = Integer.parseInt(n1) + Integer.parseInt(n2);
            req.setAttribute("mySum", sum);
            // Forward to square servlet
            req.getRequestDispatcher("/square").forward(req, res);
        } else {
            // This is what you see if you visit /add directly in browser
            res.getWriter().println("Please provide num1 and num2 parameters.");
        }
    }
}