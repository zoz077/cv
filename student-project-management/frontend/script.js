// Student Project Management System - Frontend JavaScript

// DOM Elements
const projectsTab = document.getElementById('projectsTab');
const studentsTab = document.getElementById('studentsTab');
const addProjectTab = document.getElementById('addProjectTab');
const projectsSection = document.getElementById('projectsSection');
const studentsSection = document.getElementById('studentsSection');
const addProjectSection = document.getElementById('addProjectSection');
const projectForm = document.getElementById('projectForm');
const projectsList = document.getElementById('projectsList');
const studentsList = document.getElementById('studentsList');
const projectSearch = document.getElementById('projectSearch');
const gradeFilter = document.getElementById('gradeFilter');
const studentSearch = document.getElementById('studentSearch');

// Tab switching functionality
function switchTab(activeTab, activeSection) {
    // Remove active class from all tabs and sections
    document.querySelectorAll('.tab-button').forEach(tab => tab.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(section => section.classList.remove('active'));
    
    // Add active class to clicked tab and corresponding section
    activeTab.classList.add('active');
    activeSection.classList.add('active');
}

// Event listeners for tabs
projectsTab.addEventListener('click', () => switchTab(projectsTab, projectsSection));
studentsTab.addEventListener('click', () => switchTab(studentsTab, studentsSection));
addProjectTab.addEventListener('click', () => switchTab(addProjectTab, addProjectSection));

// Sample data for demonstration
let projects = [
    {
        id: 1,
        studentName: "Ahmed Ali",
        projectTitle: "Library Management System",
        projectDescription: "A web application to manage library operations",
        grade: "A",
        submissionDate: "2023-05-15"
    },
    {
        id: 2,
        studentName: "Fatima Hassan",
        projectTitle: "E-commerce Platform",
        projectDescription: "Online shopping platform with payment integration",
        grade: "B",
        submissionDate: "2023-06-20"
    },
    {
        id: 3,
        studentName: "Mohammed Kadhim",
        projectTitle: "Student Attendance System",
        projectDescription: "System to track student attendance in classes",
        grade: "A",
        submissionDate: "2023-04-10"
    }
];

let students = [
    { id: 1, name: "Ahmed Ali", email: "ahmed@example.com", averageGrade: "A" },
    { id: 2, name: "Fatima Hassan", email: "fatima@example.com", averageGrade: "B" },
    { id: 3, name: "Mohammed Kadhim", email: "mohammed@example.com", averageGrade: "A" },
    { id: 4, name: "Sara Jaber", email: "sara@example.com", averageGrade: "C" }
];

// Function to render projects
function renderProjects(projectsToRender) {
    projectsList.innerHTML = '';
    
    if (projectsToRender.length === 0) {
        projectsList.innerHTML = '<p>No projects found.</p>';
        return;
    }
    
    projectsToRender.forEach(project => {
        const projectCard = document.createElement('div');
        projectCard.className = `project-card grade-${project.grade}`;
        projectCard.innerHTML = `
            <h3>${project.projectTitle}</h3>
            <p><strong>Student:</strong> ${project.studentName}</p>
            <p><strong>Description:</strong> ${project.projectDescription}</p>
            <p><strong>Grade:</strong> <span class="grade-${project.grade}">${project.grade}</span></p>
            <p><strong>Submitted:</strong> ${formatDate(project.submissionDate)}</p>
            <button class="edit-btn" onclick="editProject(${project.id})">Edit</button>
            <button class="delete-btn" onclick="deleteProject(${project.id})">Delete</button>
        `;
        projectsList.appendChild(projectCard);
    });
}

// Function to fetch projects from backend
async function fetchProjects() {
    try {
        const response = await fetch('/api/projects');
        if (response.ok) {
            const projectsData = await response.json();
            // Convert date strings to Date objects if needed
            projectsData.forEach(project => {
                if (typeof project.submissionDate === 'string') {
                    project.submissionDate = new Date(project.submissionDate);
                }
            });
            renderProjects(projectsData);
        } else {
            console.error('Failed to fetch projects:', response.status);
        }
    } catch (error) {
        console.error('Error fetching projects:', error);
    }
}

// Function to render students
function renderStudents(studentsToRender) {
    studentsList.innerHTML = '';
    
    if (studentsToRender.length === 0) {
        studentsList.innerHTML = '<p>No students found.</p>';
        return;
    }
    
    studentsToRender.forEach(student => {
        const studentCard = document.createElement('div');
        studentCard.className = `student-card grade-${student.averageGrade}`;
        studentCard.innerHTML = `
            <h3>${student.name}</h3>
            <p><strong>Email:</strong> ${student.email}</p>
            <p><strong>Average Grade:</strong> <span class="grade-${student.averageGrade}">${student.averageGrade}</span></p>
            <button class="edit-btn" onclick="editStudent(${student.id})">Edit</button>
            <button class="delete-btn" onclick="deleteStudent(${student.id})">Delete</button>
        `;
        studentsList.appendChild(studentCard);
    });
}

// Function to fetch students from backend
async function fetchStudents() {
    try {
        const response = await fetch('/api/students');
        if (response.ok) {
            const studentsData = await response.json();
            renderStudents(studentsData);
        } else {
            console.error('Failed to fetch students:', response.status);
        }
    } catch (error) {
        console.error('Error fetching students:', error);
    }
}

// Function to format date
function formatDate(dateString) {
    const options = { year: 'numeric', month: 'long', day: 'numeric' };
    return new Date(dateString).toLocaleDateString(undefined, options);
}

// Function to filter projects
function filterProjects() {
    const searchTerm = projectSearch.value.toLowerCase();
    const grade = gradeFilter.value;
    
    let filteredProjects = projects;
    
    if (searchTerm) {
        filteredProjects = filteredProjects.filter(project => 
            project.projectTitle.toLowerCase().includes(searchTerm) ||
            project.studentName.toLowerCase().includes(searchTerm) ||
            project.projectDescription.toLowerCase().includes(searchTerm)
        );
    }
    
    if (grade) {
        filteredProjects = filteredProjects.filter(project => project.grade === grade);
    }
    
    renderProjects(filteredProjects);
}

// Function to filter students
function filterStudents() {
    const searchTerm = studentSearch.value.toLowerCase();
    
    let filteredStudents = students;
    
    if (searchTerm) {
        filteredStudents = filteredStudents.filter(student => 
            student.name.toLowerCase().includes(searchTerm) ||
            student.email.toLowerCase().includes(searchTerm)
        );
    }
    
    renderStudents(filteredStudents);
}

// Event listeners for search and filter
projectSearch.addEventListener('input', filterProjects);
gradeFilter.addEventListener('change', filterProjects);
studentSearch.addEventListener('input', filterStudents);

// Form submission
projectForm.addEventListener('submit', async function(e) {
    e.preventDefault();
    
    const formData = {
        studentName: document.getElementById('studentName').value,
        projectTitle: document.getElementById('projectTitle').value,
        projectDescription: document.getElementById('projectDescription').value,
        grade: document.getElementById('grade').value,
        submissionDate: document.getElementById('submissionDate').value
    };
    
    try {
        const response = await fetch('/api/projects', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: new URLSearchParams(formData)
        });
        
        if (response.ok) {
            const newProject = await response.json();
            // For now, we'll use the sample data approach, but in a real app we would fetch fresh data
            projects.push(newProject);
            renderProjects(projects);
            
            // Reset form
            projectForm.reset();
            
            // Switch to projects tab to show the new project
            switchTab(projectsTab, projectsSection);
        } else {
            console.error('Failed to add project:', response.status);
        }
    } catch (error) {
        console.error('Error adding project:', error);
    }
});

// Edit and delete functions
function editProject(id) {
    const project = projects.find(p => p.id === id);
    if (!project) return;
    
    document.getElementById('studentName').value = project.studentName;
    document.getElementById('projectTitle').value = project.projectTitle;
    document.getElementById('projectDescription').value = project.projectDescription;
    document.getElementById('grade').value = project.grade;
    document.getElementById('submissionDate').value = project.submissionDate;
    
    // Remove the project from the list
    projects = projects.filter(p => p.id !== id);
    renderProjects(projects);
    
    // Switch to add project tab to edit
    switchTab(addProjectTab, addProjectSection);
}

async function deleteProject(id) {
    if (confirm('Are you sure you want to delete this project?')) {
        try {
            const response = await fetch(`/api/projects?id=${id}`, {
                method: 'DELETE'
            });
            
            if (response.ok) {
                projects = projects.filter(project => project.id !== id);
                renderProjects(projects);
            } else {
                console.error('Failed to delete project:', response.status);
            }
        } catch (error) {
            console.error('Error deleting project:', error);
        }
    }
}

function editStudent(id) {
    alert('Edit student functionality would be implemented in the full application');
}

async function deleteStudent(id) {
    if (confirm('Are you sure you want to delete this student?')) {
        try {
            const response = await fetch(`/api/students?id=${id}`, {
                method: 'DELETE'
            });
            
            if (response.ok) {
                students = students.filter(student => student.id !== id);
                renderStudents(students);
            } else {
                console.error('Failed to delete student:', response.status);
            }
        } catch (error) {
            console.error('Error deleting student:', error);
        }
    }
}

// Initialize the application
document.addEventListener('DOMContentLoaded', function() {
    fetchProjects();
    fetchStudents();
});