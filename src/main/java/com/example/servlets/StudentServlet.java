package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/student")
public class StudentServlet extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String course = request.getParameter("course");

        out.println("<html><body>");
        out.println("<h2>Student Details</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Roll No: " + roll + "<br>");
        out.println("Course: " + course);
        out.println("</body></html>");
    }
}