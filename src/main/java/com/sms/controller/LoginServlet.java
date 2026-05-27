package com.sms.controller;

import com.sms.dao.AdminDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        AdminDAO dao = new AdminDAO();

        boolean status =
                dao.checkLogin(username,password);

        if(status) {

            response.sendRedirect("admin-dashboard.jsp");

        } else {

            response.getWriter()
                    .println("Invalid Username or Password");
        }
    }
}
