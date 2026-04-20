package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class servlet1 extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Hardcoded validation (Replace with DB validation later)
        if ("admin".equals(username) && "1234".equals(password)) {
            response.sendRedirect("welcome.html"); // Redirect to welcome page
        } else {
            response.sendRedirect("error.html"); // Redirect to error page
        }
    }
}