package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/si")
public class SimpleInterestServlet extends HttpServlet
{
    public void doPost  (HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double p = Double.parseDouble(request.getParameter("p"));
        double r = Double.parseDouble(request.getParameter("r"));
        double t = Double.parseDouble(request.getParameter("t"));

        double si = (p * r * t) / 100;

        out.println("<html><body>");
        out.println("<h2>Simple Interest</h2>");
        out.println("Simple Interest = " + si);
        out.println("</body></html>");
    }
}