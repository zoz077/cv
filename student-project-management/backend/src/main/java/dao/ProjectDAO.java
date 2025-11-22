package dao;

import model.Project;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {
    
    public List<Project> getAllProjects() throws SQLException {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects ORDER BY submission_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setStudentName(rs.getString("student_name"));
                project.setProjectTitle(rs.getString("project_title"));
                project.setProjectDescription(rs.getString("project_description"));
                project.setGrade(rs.getString("grade"));
                project.setSubmissionDate(rs.getDate("submission_date"));
                projects.add(project);
            }
        }
        return projects;
    }
    
    public Project getProjectById(int id) throws SQLException {
        String sql = "SELECT * FROM projects WHERE id = ?";
        Project project = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    project = new Project();
                    project.setId(rs.getInt("id"));
                    project.setStudentName(rs.getString("student_name"));
                    project.setProjectTitle(rs.getString("project_title"));
                    project.setProjectDescription(rs.getString("project_description"));
                    project.setGrade(rs.getString("grade"));
                    project.setSubmissionDate(rs.getDate("submission_date"));
                }
            }
        }
        return project;
    }
    
    public void addProject(Project project) throws SQLException {
        String sql = "INSERT INTO projects (student_name, project_title, project_description, grade, submission_date) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, project.getStudentName());
            stmt.setString(2, project.getProjectTitle());
            stmt.setString(3, project.getProjectDescription());
            stmt.setString(4, project.getGrade());
            stmt.setDate(5, new java.sql.Date(project.getSubmissionDate().getTime()));
            
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    project.setId(generatedKeys.getInt(1));
                }
            }
        }
    }
    
    public void updateProject(Project project) throws SQLException {
        String sql = "UPDATE projects SET student_name = ?, project_title = ?, project_description = ?, grade = ?, submission_date = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, project.getStudentName());
            stmt.setString(2, project.getProjectTitle());
            stmt.setString(3, project.getProjectDescription());
            stmt.setString(4, project.getGrade());
            stmt.setDate(5, new java.sql.Date(project.getSubmissionDate().getTime()));
            stmt.setInt(6, project.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void deleteProject(int id) throws SQLException {
        String sql = "DELETE FROM projects WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
    
    public List<Project> searchProjects(String searchTerm) throws SQLException {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE student_name LIKE ? OR project_title LIKE ? OR project_description LIKE ? ORDER BY submission_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + searchTerm + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Project project = new Project();
                    project.setId(rs.getInt("id"));
                    project.setStudentName(rs.getString("student_name"));
                    project.setProjectTitle(rs.getString("project_title"));
                    project.setProjectDescription(rs.getString("project_description"));
                    project.setGrade(rs.getString("grade"));
                    project.setSubmissionDate(rs.getDate("submission_date"));
                    projects.add(project);
                }
            }
        }
        return projects;
    }
    
    public List<Project> getProjectsByGrade(String grade) throws SQLException {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE grade = ? ORDER BY submission_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, grade);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Project project = new Project();
                    project.setId(rs.getInt("id"));
                    project.setStudentName(rs.getString("student_name"));
                    project.setProjectTitle(rs.getString("project_title"));
                    project.setProjectDescription(rs.getString("project_description"));
                    project.setGrade(rs.getString("grade"));
                    project.setSubmissionDate(rs.getDate("submission_date"));
                    projects.add(project);
                }
            }
        }
        return projects;
    }
}