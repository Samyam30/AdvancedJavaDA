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


@WebServlet("/update-student")
public class UpdateStudentServlet extends HttpServlet {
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

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect("view-students.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            Student student = studentDAO.selectStudent(id);
            
            if (student != null) {
                request.setAttribute("student", student);
                request.getRequestDispatcher("edit-student.jsp").forward(request, response);
            } else {
                session.setAttribute("errorMessage", "Student not found!");
                response.sendRedirect("view-students.jsp");
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("view-students.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "An error occurred. Please try again.");
            response.sendRedirect("view-students.jsp");
        }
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
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String address = request.getParameter("address");

        // Validate form fields
        if (idParam == null || idParam.trim().isEmpty() ||
            name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            course == null || course.trim().isEmpty() ||
            address == null || address.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required!");
            if (idParam != null && !idParam.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(idParam);
                    Student student = studentDAO.selectStudent(id);
                    request.setAttribute("student", student);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            request.getRequestDispatcher("edit-student.jsp").forward(request, response);
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            
            // Create student object with updated data
            Student student = new Student(id, name.trim(), email.trim(), course.trim(), address.trim());
            
            // Update student in database
            boolean updated = studentDAO.updateStudent(student);
            
            if (updated) {
                // Success message
                session.setAttribute("successMessage", "Student updated successfully!");
                response.sendRedirect("view-students.jsp");
            } else {
                // Error message
                request.setAttribute("errorMessage", "Failed to update student. Please try again.");
                request.setAttribute("student", student);
                request.getRequestDispatcher("edit-student.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Invalid student ID!");
            request.getRequestDispatcher("edit-student.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred. Please try again.");
            request.getRequestDispatcher("edit-student.jsp").forward(request, response);
        }
    }
}

