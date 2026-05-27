package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentProfileServlet")
public class StudentProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("id", "S101");
        request.setAttribute("name", "Rahul");
        request.setAttribute("branch", "CSE");
        request.setAttribute("email", "rahul@gmail.com");

        request.getRequestDispatcher("student-profile.jsp")
                .forward(request, response);
    }
}