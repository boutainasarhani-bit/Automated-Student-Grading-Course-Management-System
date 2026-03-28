// DOM Elements
const saveAllBtn = document.getElementById('saveAllBtn');
const remindPendingBtn = document.getElementById('remindPendingBtn');
const reminderModal = document.getElementById('reminderModal');
const closeModalButtons = document.querySelectorAll('.close-modal');
const submitReminderBtn = document.getElementById('submitReminderBtn');
const studentFilter = document.getElementById('studentFilter');
const statusFilter = document.getElementById('statusFilter');
const taskDueDate = document.getElementById('taskDueDate');
const successAlert = document.getElementById('successAlert');
const errorAlert = document.getElementById('errorAlert');
const successMessage = document.getElementById('successMessage');
const errorMessage = document.getElementById('errorMessage');

// Initialize
document.addEventListener('DOMContentLoaded', initEventListeners);

function initEventListeners() {
    // Modal Controls
    closeModalButtons.forEach(btn => btn.addEventListener('click', closeModals));
    window.addEventListener('click', e => { if(e.target === reminderModal) closeModals(); });

    // Form submission
    submitReminderBtn.addEventListener('click', submitReminder);

    // Task actions
    saveAllBtn.addEventListener('click', saveAllChanges);
    remindPendingBtn.addEventListener('click', sendBulkReminder);
    studentFilter.addEventListener('input', filterStudents);
    statusFilter.addEventListener('change', () => filterByStatus(statusFilter.value));
    taskDueDate.addEventListener('change', () => filterByDate(taskDueDate.value));

    // Attach dynamic listeners to student cards
    attachCardEventListeners();
}

function attachCardEventListeners() {
    const completionCheckboxes = document.querySelectorAll('.completion-checkbox');
    const saveButtons = document.querySelectorAll('.save-btn');
    const reminderButtons = document.querySelectorAll('.reminder-btn');

    completionCheckboxes.forEach(cb => cb.addEventListener('change', () => {
        const studentId = cb.getAttribute('data-student-id');
        updateTaskCompletion(studentId, cb.checked);
    }));

    saveButtons.forEach(btn => btn.addEventListener('click', () => {
        const studentId = btn.getAttribute('data-student-id');
        saveStudentMarking(studentId);
    }));

    reminderButtons.forEach(btn => btn.addEventListener('click', () => {
        const studentId = btn.getAttribute('data-student-id');
        openReminderModal(studentId);
    }));
}

// Modal Functions
function openReminderModal(studentId) {
    const studentCard = document.querySelector(`.student-task-card[data-student-id="${studentId}"]`);
    if (!studentCard) return;

    const studentName = studentCard.getAttribute('data-student-name');
    document.getElementById('reminderStudentId').value = studentId;
    document.getElementById('reminderStudentName').textContent = studentName;

    document.getElementById('reminderSubject').value = `Complete Assignment 1 - CS101`;
    document.getElementById('reminderMessage').value = 
        `Dear ${studentName},\n\nThis is a reminder to submit your Assignment 1 (Basic Programming) for Computer Science 101. The due date was 2025-12-20.\n\nPlease submit your work as soon as possible.\n\nRegards,\n${document.querySelector('.profile-name').textContent}`;

    reminderModal.style.display = 'flex';
}

function closeModals() {
    reminderModal.style.display = 'none';
    document.getElementById('reminderForm').reset();
}

function submitReminder() {
    const studentId = document.getElementById('reminderStudentId').value;
    if (!studentId) {
        showError('Invalid student ID');
        return;
    }
    showSuccess(`Reminder sent to ${document.getElementById('reminderStudentName').textContent}`);
    closeModals();
    // Real implementation: send AJAX request to server
}

// Task functions
function updateTaskCompletion(studentId, isCompleted) {
    const card = document.querySelector(`.student-task-card[data-student-id="${studentId}"]`);
    if (!card) return;
    const badge = card.querySelector('.status-badge');

    if (isCompleted) {
        badge.textContent = 'Completed';
        badge.className = 'meta-item status-badge completed';
        card.setAttribute('data-status', 'completed');
    } else {
        badge.textContent = 'Pending';
        badge.className = 'meta-item status-badge pending';
        card.setAttribute('data-status', 'pending');
    }
    showSuccess(`Updated status for ${studentId}`);
}

function saveStudentMarking(studentId) {
    const card = document.querySelector(`.student-task-card[data-student-id="${studentId}"]`);
    if (!card) return;

    const scoreInput = card.querySelector('.score-input');
    const commentsInput = card.querySelector('.comments-input');

    const score = Number(scoreInput.value);
    const comments = commentsInput.value;

    if (score < 0 || score > 100) {
        showError('Score must be 0-100');
        return;
    }

    showSuccess(`Saved marking for ${studentId} (Score: ${score})`);
}

function saveAllChanges() {
    const cards = document.querySelectorAll('.student-task-card');
    cards.forEach(card => {
        const studentId = card.getAttribute('data-student-id');
        saveStudentMarking(studentId);
    });
    showSuccess(`All student marks saved`);
}

function sendBulkReminder() {
    const cards = document.querySelectorAll('.student-task-card[data-status="pending"], .student-task-card[data-status="overdue"]');
    showSuccess(`Reminders sent to ${cards.length} students`);
}

// Filter functions
function filterStudents() {
    const filter = this.value.toLowerCase();
    const cards = document.querySelectorAll('.student-task-card');

    cards.forEach(card => {
        const name = card.getAttribute('data-student-name').toLowerCase();
        const id = card.getAttribute('data-student-id').toLowerCase();
        const email = card.getAttribute('data-student-email').toLowerCase();

        card.style.display = (name.includes(filter) || id.includes(filter) || email.includes(filter)) ? '' : 'none';
    });
}

function filterByStatus(status) {
    const cards = document.querySelectorAll('.student-task-card');
    cards.forEach(card => {
        card.style.display = (status === 'all' || card.getAttribute('data-status') === status) ? '' : 'none';
    });
}

function filterByDate(selectedDate) {
    const cards = document.querySelectorAll('.student-task-card');
    cards.forEach(card => {
        const submittedAt = card.getAttribute('data-submitted-at');
        if (!submittedAt || submittedAt > selectedDate) {
            card.style.display = 'none';
        } else {
            card.style.display = '';
        }
    });
}

// Utility functions
function showSuccess(message) {
    successMessage.textContent = message;
    successAlert.style.display = 'flex';
    errorAlert.style.display = 'none';
    setTimeout(() => successAlert.style.display = 'none', 3000);
}

function showError(message) {
    errorMessage.textContent = message;
    errorAlert.style.display = 'flex';
    successAlert.style.display = 'none';
    setTimeout(() => errorAlert.style.display = 'none', 5000);
}
