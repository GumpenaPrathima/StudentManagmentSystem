package com.sms.controller;

import java.io.IOException;

import com.sms.dao.EmployeeDAO;
import com.sms.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String name =
                request.getParameter("name");

        String department =
                request.getParameter("department");

        String email =
                request.getParameter("email");

        double salary =
                Double.parseDouble(
                        request.getParameter("salary"));

        Employee e = new Employee();

        e.setId(id);
        e.setName(name);
        e.setDepartment(department);
        e.setEmail(email);
        e.setSalary(salary);

        EmployeeDAO dao =
                new EmployeeDAO();

        dao.updateEmployee(e);

        response.sendRedirect(
                "ViewEmployeeServlet");
    }
}