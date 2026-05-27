package com.sms.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MarksServlet")
public class MarksServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("studentName", "Rahul");
        request.setAttribute("javaMarks", "90");
        request.setAttribute("dbmsMarks", "85");
        request.setAttribute("pythonMarks", "95");

        request.getRequestDispatcher("marks.jsp")
                .forward(request, response);
    }
}