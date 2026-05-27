package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/StudentMarksServlet")
public class StudentMarksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("java", "90");
        request.setAttribute("dbms", "85");
        request.setAttribute("python", "95");

        request.getRequestDispatcher("student-marks.jsp")
                .forward(request, response);
    }
}