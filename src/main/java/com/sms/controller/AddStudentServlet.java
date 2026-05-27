package com.sms.controller;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String phone = request.getParameter("phone");

        Student s = new Student();

        s.setName(name);
        s.setEmail(email);
        s.setCourse(course);
        s.setPhone(phone);

        StudentDAO dao = new StudentDAO();

        dao.addStudent(s);

        response.sendRedirect("ViewStudentServlet");
    }
}