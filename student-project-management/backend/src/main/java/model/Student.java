package model;

import java.util.Date;

public class Student {
    private int id;
    private String name;
    private String email;
    private String averageGrade;
    
    public Student() {}
    
    public Student(int id, String name, String email, String averageGrade) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.averageGrade = averageGrade;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAverageGrade() {
        return averageGrade;
    }
    
    public void setAverageGrade(String averageGrade) {
        this.averageGrade = averageGrade;
    }
}