package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/course")
public class CourseServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();


        String course = request.getParameter("course");

        out.println("<html><body>");
        out.println("<h2>Selected Course</h2>");
        out.println("You selected: " + course);
        out.println("</body></html>");
    }
}


