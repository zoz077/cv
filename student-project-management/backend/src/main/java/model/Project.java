package model;

import java.util.Date;

public class Project {
    private int id;
    private String studentName;
    private String projectTitle;
    private String projectDescription;
    private String grade;
    private Date submissionDate;
    
    public Project() {}
    
    public Project(int id, String studentName, String projectTitle, String projectDescription, String grade, Date submissionDate) {
        this.id = id;
        this.studentName = studentName;
        this.projectTitle = projectTitle;
        this.projectDescription = projectDescription;
        this.grade = grade;
        this.submissionDate = submissionDate;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getProjectTitle() {
        return projectTitle;
    }
    
    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }
    
    public String getProjectDescription() {
        return projectDescription;
    }
    
    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public Date getSubmissionDate() {
        return submissionDate;
    }
    
    public void setSubmissionDate(Date submissionDate) {
        this.submissionDate = submissionDate;
    }
}