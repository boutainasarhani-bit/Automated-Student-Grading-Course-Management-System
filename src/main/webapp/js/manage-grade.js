/**
 * 
 */
// DOM Elements
const addGradeBtn = document.getElementById('addGradeBtn');
const calculateFinalGradesBtn = document.getElementById('calculateFinalGradesBtn');
const exportGradesBtn = document.getElementById('exportGradesBtn');
const bulkGradeUpload = document.getElementById('bulkGradeUpload');
const addGradeModal = document.getElementById('addGradeModal');
const editGradeModal = document.getElementById('editGradeModal');
const closeModalButtons = document.querySelectorAll('.close-modal');
const submitAddGradeBtn = document.getElementById('submitAddGradeBtn');
const submitEditGradeBtn = document.getElementById('submitEditGradeBtn');
const studentFilter = document.getElementById('studentFilter');
const gradeStatusFilter = document.getElementById('gradeStatus');
const successAlert = document.getElementById('successAlert');
const errorAlert = document.getElementById('errorAlert');
const successMessage = document.getElementById('successMessage');
const errorMessage = document.getElementById('errorMessage');
const editGradeButtons = document.querySelectorAll('.editGradeBtn');

// Initialize Page
document.addEventListener('DOMContentLoaded', function() {
    initEventListeners();
});

// Initialize All Event Listeners
function initEventListeners() {
    // Modal Controls
    addGradeBtn.addEventListener('click', openAddGradeModal);
    closeModalButtons.forEach(btn => {
        btn.addEventListener('click', closeModals);
    });

    // Form Submissions
    submitAddGradeBtn.addEventListener('click', submitAddGrade);
    submitEditGradeBtn.addEventListener('click', submitEditGrade);

    // Grade Actions
    calculateFinalGradesBtn.addEventListener('click', calculateFinalGrades);
    exportGradesBtn.addEventListener('click', exportGrades);
    bulkGradeUpload.addEventListener('change', uploadBulkGrades);

    // Filters
    studentFilter.addEventListener('input', filterStudents);
    gradeStatusFilter.addEventListener('change', filterByGradeStatus);

    // Edit Grade Buttons
    editGradeButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            const studentId = btn.getAttribute('data-student-id');
            openEditGradeModal(studentId);
        });
    });

    // Close modal when clicking outside
    window.addEventListener('click', function(e) {
        if (e.target === addGradeModal) closeModals();
        if (e.target === editGradeModal) closeModals();
    });
}

// Modal Functions
function openAddGradeModal() {
    addGradeModal.style.display = 'flex';
}

function openEditGradeModal(studentId) {
    // Populate edit form with student data (placeholder values)
    document.getElementById('editStudentId').value = studentId;
    
    // Sample data based on student ID
    let studentName = '';
    let assignment1 = '';
    let assignment2 = '';
    let midterm = '';
    let finalExam = '';

    switch(studentId) {
        case 'STU001':
            studentName = 'John Doe';
            assignment1 = '85';
            assignment2 = '90';
            midterm = '88';
            finalExam = '92';
            break;
        case 'STU002':
            studentName = 'Jane Smith';
            assignment1 = '75';
            assignment2 = '68';
            midterm = '70';
            finalExam = '65';
            break;
        case 'STU003':
            studentName = 'Michael Brown';
            assignment1 = '55';
            assignment2 = '48';
            midterm = '50';
            finalExam = '52';
            break;
        case 'STU004':
            studentName = 'Sarah Johnson';
            assignment1 = '';
            assignment2 = '';
            midterm = '';
            finalExam = '';
            break;
    }

    document.getElementById('editStudentName').value = studentName;
    document.getElementById('editAssignment1').value = assignment1;
    document.getElementById('editAssignment2').value = assignment2;
    document.getElementById('editMidterm').value = midterm;
    document.getElementById('editFinalExam').value = finalExam;
    document.getElementById('editComments').value = '';

    editGradeModal.style.display = 'flex';
}

function closeModals() {
    addGradeModal.style.display = 'none';
    editGradeModal.style.display = 'none';
    // Reset forms
    document.getElementById('addGradeForm').reset();
    document.getElementById('editGradeForm').reset();
}

// Form Submission Functions
function submitAddGrade() {
    const studentId = document.getElementById('studentSelect').value;
    const gradeType = document.getElementById('gradeTypeSelect').value;
    const gradeValue = document.getElementById('gradeValue').value;

    if (!studentId || !gradeType || !gradeValue) {
        showError('Please fill in all required fields');
        return;
    }

    // Show success message
    showSuccess(`Grade added successfully for student ID: ${studentId}`);
    closeModals();
    // In real implementation: submit form to server
}

function submitEditGrade() {
    const studentId = document.getElementById('editStudentId').value;
    
    if (!studentId) {
        showError('Invalid student ID');
        return;
    }

    // Show success message
    showSuccess(`Grade updated successfully for student ID: ${studentId}`);
    closeModals();
    // In real implementation: submit form to server
}

// Grade Action Functions
function calculateFinalGrades() {
    if (confirm('Are you sure you want to recalculate final grades for all students?')) {
        showSuccess('Final grades calculated successfully!');
        // In real implementation: call server to recalculate grades
    }
}

function exportGrades() {
    showSuccess('Grades exported to CSV successfully!');
    // In real implementation: trigger file download from server
}

function uploadBulkGrades(event) {
    const file = event.target.files[0];
    if (!file) return;

    // Validate file type
    const allowedTypes = ['text/csv', 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet', 'application/vnd.ms-excel'];
    if (!allowedTypes.includes(file.type)) {
        showError('Invalid file type. Please upload CSV or Excel file.');
        return;
    }

    showSuccess(`Bulk grades uploaded successfully! File: ${file.name}`);
    // Reset file input
    bulkGradeUpload.value = '';
    // In real implementation: upload file to server
}

// Filter Functions
function filterStudents() {
    const filter = this.value.toLowerCase();
    const rows = document.querySelectorAll('.grade-table tbody tr');
    
    rows.forEach(row => {
        const studentId = row.cells[0].textContent.toLowerCase();
        const studentName = row.cells[1].textContent.toLowerCase();
        
        if (studentId.includes(filter) || studentName.includes(filter)) {
            row.style.display = '';
        } else {
            row.style.display = 'none';
        }
    });
}

function filterByGradeStatus() {
    const status = this.value;
    const rows = document.querySelectorAll('.grade-table tbody tr');
    
    rows.forEach(row => {
        const statusCell = row.cells[7];
        const finalGradeCell = row.cells[6];
        
        if (status === 'all') {
            row.style.display = '';
        } else if (status === 'passing' && statusCell.querySelector('.status-passing')) {
            row.style.display = '';
        } else if (status === 'failing' && statusCell.querySelector('.status-failing')) {
            row.style.display = '';
        } else if (status === 'missing' && finalGradeCell.textContent === 'N/A') {
            row.style.display = '';
        } else {
            row.style.display = 'none';
        }
    });
}

// Utility Functions
function showSuccess(message) {
    successMessage.textContent = message;
    successAlert.style.display = 'flex';
    errorAlert.style.display = 'none';
    
    // Auto-hide after 3 seconds
    setTimeout(() => {
        successAlert.style.display = 'none';
    }, 3000);
}

function showError(message) {
    errorMessage.textContent = message;
    errorAlert.style.display = 'flex';
    successAlert.style.display = 'none';
    
    // Auto-hide after 5 seconds
    setTimeout(() => {
        errorAlert.style.display = 'none';
    }, 5000);
}

// Course Update Function
function updateCourse(courseId) {
    if (!courseId) return;
    // In real implementation: reload page with selected course ID
    showSuccess(`Switched to course ID: ${courseId}`);
}