package controller;

import dao.ProjectDAO;
import model.Project;
import util.DatabaseConnection;
import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

@WebServlet("/api/projects")
public class ProjectServlet extends HttpServlet {
    private ProjectDAO projectDAO;
    private Gson gson;
    
    @Override
    public void init() throws ServletException {
        projectDAO = new ProjectDAO();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            List<Project> projects;
            
            String searchTerm = request.getParameter("search");
            String gradeFilter = request.getParameter("grade");
            
            if (searchTerm != null && !searchTerm.isEmpty()) {
                projects = projectDAO.searchProjects(searchTerm);
            } else if (gradeFilter != null && !gradeFilter.isEmpty()) {
                projects = projectDAO.getProjectsByGrade(gradeFilter);
            } else {
                projects = projectDAO.getAllProjects();
            }
            
            response.getWriter().write(gson.toJson(projects));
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
            String studentName = request.getParameter("studentName");
            String projectTitle = request.getParameter("projectTitle");
            String projectDescription = request.getParameter("projectDescription");
            String grade = request.getParameter("grade");
            String submissionDateStr = request.getParameter("submissionDate");
            
            // Create new project
            Project project = new Project();
            project.setStudentName(studentName);
            project.setProjectTitle(projectTitle);
            project.setProjectDescription(projectDescription);
            project.setGrade(grade);
            
            if (submissionDateStr != null && !submissionDateStr.isEmpty()) {
                java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(submissionDateStr);
                project.setSubmissionDate(date);
            }
            
            projectDAO.addProject(project);
            
            response.getWriter().write(gson.toJson(project));
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error adding project: " + e.getMessage() + "\"}");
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
            String studentName = request.getParameter("studentName");
            String projectTitle = request.getParameter("projectTitle");
            String projectDescription = request.getParameter("projectDescription");
            String grade = request.getParameter("grade");
            String submissionDateStr = request.getParameter("submissionDate");
            
            // Create project object
            Project project = new Project();
            project.setId(id);
            project.setStudentName(studentName);
            project.setProjectTitle(projectTitle);
            project.setProjectDescription(projectDescription);
            project.setGrade(grade);
            
            if (submissionDateStr != null && !submissionDateStr.isEmpty()) {
                java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(submissionDateStr);
                project.setSubmissionDate(date);
            }
            
            projectDAO.updateProject(project);
            
            response.getWriter().write("{\"success\":true}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error updating project: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            projectDAO.deleteProject(id);
            
            response.getWriter().write("{\"success\":true}");
        } catch (SQLException e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"Error deleting project: " + e.getMessage() + "\"}");
        }
    }
}