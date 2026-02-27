package com.example.servlets;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/square")
public class ReqDisp2 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int sum = (int) req.getAttribute("mySum");
        res.getWriter().println("<h1>Final Result: " + (sum * sum) + "</h1>");
    }
}