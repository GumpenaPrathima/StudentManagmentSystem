package com.sms.controller;
import com.sms.dao.EmployeeDAO;
import com.sms.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EditEmployeeServlet")
public class EditEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        EmployeeDAO dao =
                new EmployeeDAO();

        Employee employee =
                dao.getEmployeeById(id);

        request.setAttribute(
                "employee",
                employee
        );

        request.getRequestDispatcher(
                "editEmployee.jsp"
        ).forward(request, response);
    }
}