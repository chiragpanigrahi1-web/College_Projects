package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/greater")
public class GreaterServlet extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int n1 = Integer.parseInt(request.getParameter("n1"));
        int n2 = Integer.parseInt(request.getParameter("n2"));

        int greater = (n1 > n2) ? n1 : n2;

        out.println("<html><body>");
        out.println("<h2>Greater Number</h2>");
        out.println("Greater number is: " + greater);
        out.println("</body></html>");
    }
}