package com.example.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/hobby")
public class HobbyServlet extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String hobbies[] = request.getParameterValues("hobby");

        out.println("<html><body>");
        out.println("<h2>Selected Hobbies</h2>");

        if(hobbies != null)
        {
            for(String h : hobbies)
            {
                out.println(h + "<br>");
            }
        }
        else
        {
            out.println("No hobby selected");
        }

        out.println("</body></html>");
    }
}