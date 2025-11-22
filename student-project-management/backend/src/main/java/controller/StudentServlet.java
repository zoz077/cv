package controller;

import dao.StudentDAO;
import model.Student;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

@WebServlet("/api/students")
public class StudentServlet extends HttpServlet {
    private StudentDAO studentDAO;
    private Gson gson;
    
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            List<Student> students;
            
            String searchTerm = request.getParameter("search");
            
            if (searchTerm != null && !searchTerm.isEmpty()) {
                students = studentDAO.searchStudents(searchTerm);
            } else {
                students = studentDAO.getAllStudents();
            }
            
            response.getWriter().write(gson.toJson(students));
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Database error: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Parse request parameters
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String averageGrade = request.getParameter("averageGrade");
            
            // Create new student
            Student student = new Student();
            student.setName(name);
            student.setEmail(email);
            student.setAverageGrade(averageGrade);
            
            studentDAO.addStudent(student);
            
            response.getWriter().write(gson.toJson(student));
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error adding student: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Parse request parameters
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String averageGrade = request.getParameter("averageGrade");
            
            // Create student object
            Student student = new Student();
            student.setId(id);
            student.setName(name);
            student.setEmail(email);
            student.setAverageGrade(averageGrade);
            
            studentDAO.updateStudent(student);
            
            response.getWriter().write("{\"success\":true}");
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error updating student: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            studentDAO.deleteStudent(id);
            
            response.getWriter().write("{\"success\":true}");
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error deleting student: " + e.getMessage() + "\"}");
        }
    }
}