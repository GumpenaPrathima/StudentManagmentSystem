package com.sms.controller;


import com.sms.dao.EmployeeDAO;
import com.sms.dao.StudentDAO;
import com.sms.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet
        extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String course =
                request.getParameter("course");

        Student student =
                new Student();

        student.setId(id);
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        StudentDAO dao =
                new StudentDAO();

        boolean status =
                dao.updateStudent(student);

        if (status) {

            response.sendRedirect(
                    "ViewStudentServlet");

        } else {

            response.getWriter()
                    .println("Update Failed");
        }
    }
}