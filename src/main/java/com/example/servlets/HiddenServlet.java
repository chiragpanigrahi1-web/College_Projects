package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/hidden")
public class HiddenServlet extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String college = request.getParameter("college");

        out.println("<html><body>");
        out.println("<h2>Hidden Field Data</h2>");
        out.println("Name: " + name + "<br>");
        out.println("College: " + college);
        out.println("</body></html>");
    }
}