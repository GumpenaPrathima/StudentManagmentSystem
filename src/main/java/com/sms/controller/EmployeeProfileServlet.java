package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeProfileServlet")
public class EmployeeProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Sample employee data
        request.setAttribute("id", "EMP101");
        request.setAttribute("name", "John");
        request.setAttribute("department", "CSE");
        request.setAttribute("email", "john@gmail.com");

        // Forward to JSP
        request.getRequestDispatcher("employee-profile.jsp")
                .forward(request, response);
    }
}