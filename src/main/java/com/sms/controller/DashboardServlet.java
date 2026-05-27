package com.sms.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
                request.getSession(false);

        if (session == null ||
                session.getAttribute("user") == null) {

            response.sendRedirect("login-form.jsp");
            return;
        }

        String role =
                (String) session.getAttribute("role");

        if (role.equals("admin")) {

            response.sendRedirect("admin-dashboard.jsp");

        } else if (role.equals("employee")) {

            response.sendRedirect("employee-dashboard.jsp");

        } else {

            response.sendRedirect("student-dashboard.jsp");
        }
    }
}