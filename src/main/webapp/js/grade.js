const gradeTypeSelect = document.getElementById('gradeType');
const gradeStatusSelect = document.getElementById('gradeStatus');
const studentSearchInput = document.getElementById('studentSearch');
const gradeTableRows = document.querySelectorAll('.grade-table tbody tr');

function filterGrades() {
    const type = gradeTypeSelect.value.toLowerCase();
    const status = gradeStatusSelect.value.toLowerCase();
    const search = studentSearchInput.value.toLowerCase();

    gradeTableRows.forEach(row => {
        const rowGrade = row.dataset.grade.toLowerCase();
        const rowStatus = row.dataset.status.toLowerCase();
        const name = row.dataset.studentname;
        const id = row.dataset.studentid;
        const email = row.dataset.email;

        let show = true;

        if (type !== 'all grades' && type !== rowGrade) show = false;

        if (status !== 'all students' && status !== rowStatus) show = false;

        if (search && !name.includes(search) && !id.includes(search) && !email.includes(search)) show = false;

        row.style.display = show ? '' : 'none';
    });
}

gradeTypeSelect.addEventListener('change', filterGrades);
gradeStatusSelect.addEventListener('change', filterGrades);
studentSearchInput.addEventListener('input', filterGrades);
