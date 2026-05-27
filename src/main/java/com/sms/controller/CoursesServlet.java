package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CoursesServlet")
public class CoursesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("course1", "Java");
        request.setAttribute("course2", "DBMS");
        request.setAttribute("course3", "Python");

        request.getRequestDispatcher("student-courses.jsp")
                .forward(request, response);
    }
}