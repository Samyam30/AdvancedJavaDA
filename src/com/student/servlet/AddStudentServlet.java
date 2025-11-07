package com.student.servlet;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;

   
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("isLoggedIn") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        request.getRequestDispatcher("add-student.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute("isLoggedIn") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String address = request.getParameter("address");

        // Validate form fields
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            course == null || course.trim().isEmpty() ||
            address == null || address.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required!");
            request.getRequestDispatcher("add-student.jsp").forward(request, response);
            return;
        }

        try {
            // Create new student object
            Student student = new Student(name.trim(), email.trim(), course.trim(), address.trim());
            
            // Insert student into database
            boolean inserted = studentDAO.insertStudent(student);
            
            if (inserted) {
                // Success message
                session.setAttribute("successMessage", "Student added successfully!");
                response.sendRedirect("view-students.jsp");
            } else {
                // Error message
                request.setAttribute("errorMessage", "Failed to add student. Please try again.");
                request.getRequestDispatcher("add-student.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred. Please try again.");
            request.getRequestDispatcher("add-student.jsp").forward(request, response);
        }
    }
}

