<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.student.dao.StudentDAO" %>
<%@ page import="com.student.model.Student" %>
<%@ page import="java.util.List" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    // Check if user is logged in
    HttpSession sessionObj = request.getSession(false);
    if (sessionObj == null || sessionObj.getAttribute("isLoggedIn") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    // Get all students from database
    StudentDAO studentDAO = new StudentDAO();
    List<Student> students = studentDAO.selectAllStudents();
    
    // Get success/error messages from session
    String successMessage = (String) sessionObj.getAttribute("successMessage");
    String errorMessage = (String) sessionObj.getAttribute("errorMessage");
    
    // Remove messages from session after displaying
    if (successMessage != null) {
        sessionObj.removeAttribute("successMessage");
    }
    if (errorMessage != null) {
        sessionObj.removeAttribute("errorMessage");
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Students - Student Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .container {
            margin-top: 30px;
        }
        .card {
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            border: none;
            border-radius: 10px;
        }
        .card-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 10px 10px 0 0 !important;
        }
        .table {
            margin-bottom: 0;
        }
        .table thead th {
            background-color: #f8f9fa;
            border-bottom: 2px solid #dee2e6;
        }
        .btn-sm {
            padding: 0.25rem 0.5rem;
            font-size: 0.875rem;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="view-students.jsp">Student Management System</a>
            <div class="navbar-nav ms-auto">
                <span class="navbar-text me-3">
                    Welcome, <%= sessionObj.getAttribute("username") %>
                </span>
                <a class="nav-link" href="add-student.jsp">Add Student</a>
                <a class="nav-link" href="logout">Logout</a>
            </div>
        </div>
    </nav>
    
    <div class="container">
        <div class="card">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h4 class="mb-0">Student Dashboard</h4>
                <a href="add-student.jsp" class="btn btn-light btn-sm">
                    <i class="bi bi-plus-circle"></i> Add New Student
                </a>
            </div>
            <div class="card-body">
                <%-- Display success message --%>
                <%
                    if (successMessage != null) {
                %>
                    <div class="alert alert-success alert-dismissible fade show" role="alert">
                        <%= successMessage %>
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                <%
                    }
                %>
                
                <%-- Display error message --%>
                <%
                    if (errorMessage != null) {
                %>
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <%= errorMessage %>
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                <%
                    }
                %>
                
                <%-- Display students table --%>
                <%
                    if (students == null || students.isEmpty()) {
                %>
                    <div class="alert alert-info" role="alert">
                        <i class="bi bi-info-circle"></i> No students found. Click "Add New Student" to add your first student.
                    </div>
                <%
                    } else {
                %>
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Email</th>
                                    <th>Course</th>
                                    <th>Address</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    for (Student student : students) {
                                %>
                                    <tr>
                                        <td><%= student.getId() %></td>
                                        <td><%= student.getName() %></td>
                                        <td><%= student.getEmail() %></td>
                                        <td><%= student.getCourse() %></td>
                                        <td><%= student.getAddress() %></td>
                                        <td>
                                            <a href="update-student?id=<%= student.getId() %>" 
                                               class="btn btn-primary btn-sm" title="Edit">
                                                <i class="bi bi-pencil-square"></i> Edit
                                            </a>
                                            <a href="delete-student?id=<%= student.getId() %>" 
                                               class="btn btn-danger btn-sm" 
                                               onclick="return confirm('Are you sure you want to delete this student?');" 
                                               title="Delete">
                                                <i class="bi bi-trash"></i> Delete
                                            </a>
                                        </td>
                                    </tr>
                                <%
                                    }
                                %>
                            </tbody>
                        </table>
                    </div>
                    <div class="mt-3">
                        <p class="text-muted">Total Students: <strong><%= students.size() %></strong></p>
                    </div>
                <%
                    }
                %>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

