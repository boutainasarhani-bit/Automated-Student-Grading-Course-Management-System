/**
 * 
 */
document.addEventListener('DOMContentLoaded', function() {
    // Core Elements
    const departmentDropdown = document.getElementById('department');
    const courseTemplates = document.getElementById('courseTemplates');
    const courseDetails = document.getElementById('courseDetails');
    const courseCodeInput = document.getElementById('courseCode');
    const courseCodeHint = document.getElementById('courseCodeHint');
    const courseNameInput = document.getElementById('courseName');
    const creditsInput = document.getElementById('credits');
    const templateButtonsContainer = document.getElementById('templateButtonsContainer');
    const departmentSpecificFields = document.getElementById('departmentSpecificFields');
    const submitBtn = document.getElementById('submitCourseBtn');
    const addCourseForm = document.getElementById('addCourseForm');

    // Safety Check
    if (!departmentDropdown || !courseDetails || !submitBtn) {
        console.warn('Add Course: Critical elements missing');
        return;
    }

    // Department Configuration 
    const departmentConfig = {
        "Information Engineering": {
            prefix: "IE-",
            hint: "Use format: IE-XXX (e.g., IE-201 for Data Structures)",
            defaultCredits: 3,
            templates: [
                { code: "IE-101", name: "Programming Basics" },
                { code: "IE-201", name: "Data Structures" },
                { code: "IE-301", name: "Software Engineering" }
            ],
            specificFields: `
                <h5>Information Engineering Specifics</h5>
                <div class="form-group">
                    <label for="progLang"><i class="fas fa-code"></i> Programming Language *</label>
                    <select id="progLang" name="progLang" class="form-control" required>
                        <option value="" disabled selected>Select language</option>
                        <option value="Python">Python</option>
                        <option value="Java">Java</option>
                        <option value="C++">C++</option>
                        <option value="JavaScript">JavaScript</option>
                    </select>
                </div>
            `
        },
        "Artificial Intelligence (AI)": {
            prefix: "AI-",
            hint: "Use format: AI-XXX (e.g., AI-101 for Intro to ML)",
            defaultCredits: 3,
            templates: [
                { code: "AI-101", name: "Intro to Machine Learning" },
                { code: "AI-201", name: "Neural Networks" },
                { code: "AI-301", name: "AI Ethics" }
            ],
            specificFields: `
                <h5>AI Specifics</h5>
                <div class="form-group">
                    <label for="aiSubfield"><i class="fas fa-brain"></i> AI Subfield *</label>
                    <select id="aiSubfield" name="aiSubfield" class="form-control" required>
                        <option value="" disabled selected>Select subfield</option>
                        <option value="Machine Learning">Machine Learning</option>
                        <option value="Neural Networks">Neural Networks</option>
                        <option value="Computer Vision">Computer Vision</option>
                        <option value="Natural Language Processing">Natural Language Processing</option>
                    </select>
                </div>
            `
        },
        "Science": {
            prefix: "SCI-",
            hint: "Use format: SCI-XXX (e.g., SCI-105 for General Chemistry)",
            defaultCredits: 3,
            templates: [
                { code: "SCI-101", name: "General Physics" },
                { code: "SCI-105", name: "General Chemistry" },
                { code: "SCI-201", name: "Biology Lab" }
            ],
            specificFields: `
                <h5>Science Specifics</h5>
                <div class="form-group">
                    <label for="courseType"><i class="fas fa-flask"></i> Course Type *</label>
                    <select id="courseType" name="courseType" class="form-control" required>
                        <option value="" disabled selected>Select type</option>
                        <option value="Theory">Theory</option>
                        <option value="Lab">Lab</option>
                        <option value="Hybrid">Hybrid (Theory + Lab)</option>
                    </select>
                </div>
            `
        },
        "Music": {
            prefix: "MUS-",
            hint: "Use format: MUS-XXX (e.g., MUS-202 for Music Theory I)",
            defaultCredits: 2,
            templates: [
                { code: "MUS-101", name: "Music Theory I" },
                { code: "MUS-201", name: "Piano Performance" },
                { code: "MUS-301", name: "Music Production" }
            ],
            specificFields: `
                <h5>Music Specifics</h5>
                <div class="form-group">
                    <label for="instrument"><i class="fas fa-music"></i> Instrument/Genre *</label>
                    <select id="instrument" name="instrument" class="form-control" required>
                        <option value="" disabled selected>Select option</option>
                        <option value="Piano">Piano</option>
                        <option value="Guitar">Guitar</option>
                        <option value="Vocal">Vocal</option>
                        <option value="Classical">Classical</option>
                        <option value="Jazz">Jazz</option>
                    </select>
                </div>
            `
        },
        "Mathematics": {
            prefix: "MATH-",
            hint: "Use format: MATH-XXX (e.g., MATH-101 for Algebra)",
            defaultCredits: 3,
            templates: [
                { code: "MATH-101", name: "Algebra I" },
                { code: "MATH-201", name: "Calculus I" },
                { code: "MATH-301", name: "Statistics" }
            ],
            specificFields: `
                <h5>Mathematics Specifics</h5>
                <div class="form-group">
                    <label for="mathLevel"><i class="fas fa-calculator"></i> Difficulty Level *</label>
                    <select id="mathLevel" name="mathLevel" class="form-control" required>
                        <option value="" disabled selected>Select level</option>
                        <option value="Basic">Basic</option>
                        <option value="Intermediate">Intermediate</option>
                        <option value="Advanced">Advanced</option>
                    </select>
                </div>
            `
        },
        "Physics": {
            prefix: "PHYS-",
            hint: "Use format: PHYS-XXX (e.g., PHYS-110 for Mechanics)",
            defaultCredits: 3,
            templates: [
                { code: "PHYS-101", name: "Classical Mechanics" },
                { code: "PHYS-201", name: "Thermodynamics" },
                { code: "PHYS-301", name: "Quantum Physics" }
            ],
            specificFields: `
                <h5>Physics Specifics</h5>
                <div class="form-group">
                    <label for="physBranch"><i class="fas fa-atom"></i> Physics Branch *</label>
                    <select id="physBranch" name="physBranch" class="form-control" required>
                        <option value="" disabled selected>Select branch</option>
                        <option value="Classical">Classical</option>
                        <option value="Modern">Modern</option>
                        <option value="Applied">Applied</option>
                    </select>
                </div>
            `
        },
        "Computer Science": {
            prefix: "CS-",
            hint: "Use format: CS-XXX (e.g., CS-101 for Programming Basics)",
            defaultCredits: 3,
            templates: [
                { code: "CS-101", name: "Programming Basics" },
                { code: "CS-201", name: "Algorithms" },
                { code: "CS-301", name: "Database Systems" }
            ],
            specificFields: `
                <h5>Computer Science Specifics</h5>
                <div class="form-group">
                    <label for="csFocus"><i class="fas fa-laptop-code"></i> Focus Area *</label>
                    <select id="csFocus" name="csFocus" class="form-control" required>
                        <option value="" disabled selected>Select focus</option>
                        <option value="Software Development">Software Development</option>
                        <option value="Data Science">Data Science</option>
                        <option value="Cybersecurity">Cybersecurity</option>
                    </select>
                </div>
            `
        }
    };


    // Reset form to initial state
    function resetForm() {
        courseTemplates.classList.add('hidden');
        courseDetails.classList.add('hidden');
        courseCodeInput.value = '';
        courseNameInput.value = '';
        creditsInput.value = '';
        templateButtonsContainer.innerHTML = '';
        departmentSpecificFields.innerHTML = '';
        submitBtn.disabled = true;
    }

    // Populate course templates for selected department
    function populateTemplates(deptConfig) {
        templateButtonsContainer.innerHTML = '';
        deptConfig.templates.forEach(template => {
            const btn = document.createElement('button');
            btn.type = 'button';
            btn.className = 'template-btn';
            btn.textContent = `${template.code} - ${template.name}`;
            btn.addEventListener('click', () => {
                courseCodeInput.value = template.code;
                courseNameInput.value = template.name;
            });
            templateButtonsContainer.appendChild(btn);
        });
    }

    // Populate department-specific fields
    function populateDeptSpecificFields(deptConfig) {
        departmentSpecificFields.innerHTML = deptConfig.specificFields;
    }

    // Update form when department is selected
    function handleDepartmentChange() {
        const selectedDept = departmentDropdown.value;
        
        // Reset if no department selected
        if (!selectedDept || !departmentConfig[selectedDept]) {
            resetForm();
            courseCodeHint.textContent = "Select a department for a pre-filled prefix";
            return;
        }

        // Get department config
        const deptConfig = departmentConfig[selectedDept];
        
        // Show templates and course details
        courseTemplates.classList.remove('hidden');
        courseDetails.classList.remove('hidden');
        
        // Update course code
        courseCodeInput.value = deptConfig.prefix;
        courseCodeHint.textContent = deptConfig.hint;
        
        // Set default credits
        creditsInput.value = deptConfig.defaultCredits;
        
        // Populate templates and specific fields
        populateTemplates(deptConfig);
        populateDeptSpecificFields(deptConfig);
        
        // Enable submit button
        submitBtn.disabled = false;
    }

  
    // Department change
    departmentDropdown.addEventListener('change', handleDepartmentChange);
    
    // Form submission (add validation for course code format)
    addCourseForm.addEventListener('submit', function(e) {
        const courseCode = courseCodeInput.value.trim();
        const deptConfig = departmentConfig[departmentDropdown.value];
        
        // Validate course code format
        if (!courseCode.startsWith(deptConfig.prefix) || courseCode.length < 5) {
            e.preventDefault();
            alert(`Invalid course code! Use format: ${deptConfig.prefix}XXX (e.g., ${deptConfig.prefix}101)`);
            courseCodeInput.focus();
        }
    });

    // Initial reset
    resetForm();
});