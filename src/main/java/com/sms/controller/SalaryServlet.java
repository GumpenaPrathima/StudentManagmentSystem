package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SalaryServlet")
public class SalaryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("salary", "45000");
        request.setAttribute("month", "May");

        request.getRequestDispatcher("salary.jsp")
                .forward(request, response);
    }
}
