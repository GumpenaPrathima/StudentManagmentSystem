package com.sms.controller;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(request.getParameter("id"));

        StudentDAO dao = new StudentDAO();

        Student s = dao.getStudentById(id);

        request.setAttribute("student", s);

        request.getRequestDispatcher("editStudent.jsp")
                .forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(request.getParameter("id"));

        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String course =
                request.getParameter("course");

        String phone =
                request.getParameter("phone");

        Student s = new Student();

        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setCourse(course);
        s.setPhone(phone);

        StudentDAO dao = new StudentDAO();

        dao.updateStudent(s);

        response.sendRedirect("ViewStudentServlet");
    }
}