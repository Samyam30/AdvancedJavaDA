package com.student.servlet;

import com.student.dao.StudentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet {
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
            session.setAttribute("errorMessage", "Invalid student ID!");
            response.sendRedirect("view-students.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            boolean deleted = studentDAO.deleteStudent(id);
            
            if (deleted) {
                session.setAttribute("successMessage", "Student deleted successfully!");
            } else {
                session.setAttribute("errorMessage", "Failed to delete student. Please try again.");
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Invalid student ID!");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "An error occurred. Please try again.");
        }
        
        response.sendRedirect("view-students.jsp");
    }
}

