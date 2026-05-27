package com.sms.controller;

import com.sms.dao.EmployeeDAO;
import com.sms.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/ViewEmployeeServlet")
public class ViewEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        EmployeeDAO dao =
                new EmployeeDAO();

        List<Employee> employees =
                dao.getAllEmployees();

        request.setAttribute(
                "employees",
                employees
        );

        request.getRequestDispatcher(
                "ViewEmployee.jsp"
        ).forward(request, response);
    }
}