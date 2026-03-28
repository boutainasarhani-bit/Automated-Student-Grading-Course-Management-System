

/**
 * Tab switching for the Course Details page
 */
document.addEventListener("DOMContentLoaded", () => {

	const tabButtons = document.querySelectorAll(".tab-btn");
	const tabContents = document.querySelectorAll(".tab-content");

	tabButtons.forEach(btn => {
		btn.addEventListener("click", () => {

			tabButtons.forEach(b => b.classList.remove("active"));

			btn.classList.add("active");

			tabContents.forEach(c => c.classList.remove("active"));

			const tabName = btn.getAttribute("data-tab");
			document.getElementById(tabName + "-tab").classList.add("active");
		});
	});

});














/**
 * the ajax use to upload data inot databas 
 */

document.getElementById('resourceForm').addEventListener('submit', function(e) {
	e.preventDefault();

	const formData = new FormData(this);
	formData.append('courseId', COURSE_ID);

	fetch(`${document.body.dataset.context}/resource`, {
		method: 'POST',
		body: formData
	})
		.then(res => res.json())
		.then(data => {
			if (data.status === 'success') {
				alert('Resource uploaded!');
				this.reset();
				loadCourseResources(COURSE_ID);
			} else {
				alert('Error: ' + data.message);
			}
		})
		.catch(err => {
			console.error(err);
			alert('Upload failed. See console.');
		});
});



/**
 * to view slide and to see them list of them 
 * 
 * 
 */
function loadCourseResources(COURSE_ID) {
	fetch(`${document.body.dataset.context}/resource?action=getCourseResources&courseId=${COURSE_ID}`)
		.then(res => res.json())
		.then(data => {
			const table = document.getElementById('resourcesTable');
			const emptyState = document.getElementById('resourcesEmptyState');
			const tbody = document.getElementById('slideTableBody');

			tbody.innerHTML = '';

			if (!data.resources || data.resources.length === 0) {
				table.style.display = 'none';
				emptyState.style.display = 'block';
				return;
			}

			emptyState.style.display = 'none';
			table.style.display = 'table';

			data.resources.forEach(r => {
				const tr = document.createElement('tr');

				// File/Link preview button
				let previewBtn = '';
				if (r.resourceType === 'link') {
					previewBtn = `<a href="${r.linkUrl}" target="_blank" class="btn-preview">Open Link</a>`;
				} else if (r.filePath) {
					previewBtn = `<button class="btn-preview" onclick="previewFile('${r.filePath}', '${r.resourceName}')">View</button>`;
				}

				tr.innerHTML = `
				              <td>${r.resourceName}</td>
				              <td>${r.resourceType}</td>
				              <td>${r.description || ''}</td>
				              <td>${r.uploadDate}</td>
							<td>
							        <button class="btn-view" onclick="previewFile('${r.filePath}', '${r.resourceName}')">View</button>
							        <button class="btn-delete" onclick="deleteResource(${r.resourceId})">Delete</button>
							    </td>					
							
				          `;
				tbody.appendChild(tr);
			});
		})
		.catch(err => console.error('Error loading resources:', err));
}

// Call after DOM loaded
document.addEventListener('DOMContentLoaded', () => {
	loadCourseResources(COURSE_ID);
});

/**
 * to see the view of the pdf doc 
 */
function previewFile(filePath, fileName) {
	const modal = document.getElementById('slidePreviewModal');
	const modalTitle = document.getElementById('slidePreviewTitle');
	const modalBody = document.getElementById('slidePreviewBody');

	modalTitle.textContent = fileName;
	modalBody.innerHTML = '';

	const context = document.body.dataset.context;
	const fullPath = context + "/" + filePath;

	const ext = filePath.split('.').pop().toLowerCase();

	if (ext === 'pdf') {
		modalBody.innerHTML = `<iframe src="${fullPath}" style="width:100%; height:100vh;" frameborder="0"></iframe>`;
	}
	else if (['png', 'jpg', 'jpeg', 'gif', 'webp'].includes(ext)) {
		modalBody.innerHTML = `<img src="${fullPath}" style="width:100%; max-height:900px; object-fit:contain;">`;
	}
	else if (['mp4', 'webm'].includes(ext)) {
		modalBody.innerHTML = `
            <video controls style="width:100%; max-height:600px;">
                <source src="${fullPath}">
            </video>`;
	}
	else if (['ppt', 'pptx'].includes(ext)) {
		modalBody.innerHTML = `
	        <iframe 
	            src="https://view.officeapps.live.com/op/embed.aspx?src=${encodeURIComponent(fullPath)}"
	            style="width:100%; height:80vh;" 
	            frameborder="0">
	        </iframe>`;
	}
	else if (['doc', 'docx'].includes(ext)) {
		modalBody.innerHTML = `<a href="${fullPath}" target="_blank">Download ${fileName}</a>`;
	}


	else {
		modalBody.innerHTML = `<p>Preview not available for this type.</p>`;
	}

	modal.style.display = "block";
}
/**
 * 
 * for preview close 
 */
function closeSlidePreview() {
	document.getElementById("slidePreviewModal").style.display = "none";
	document.getElementById("slidePreviewBody").innerHTML = "";
}






/**
 * 
 * to delete Rescourse uploaded by the teacher 
 * 
 */

function deleteResource(resourceId, filePath) {
	if (!confirm("Are you sure you want to delete this resource?")) return;

	const context = document.body.dataset.context;

	const url = `${context}/resource?action=deleteResource&resourceId=${resourceId}&filePath=${encodeURIComponent(filePath)}`;

	fetch(url, { method: "GET" })
		.then(res => res.json())
		.then(data => {
			if (data.status === "success") {
				alert("Resource deleted successfully");
				loadCourseResources(COURSE_ID);
			} else {
				alert("Failed to delete resource");
			}
		})
		.catch(err => console.error("Error deleting resource:", err));
}


/**
 * 
 * to delete course course  uploaded by teacher
 * 
 * 
 */


function deleteCourse(courseId, courseCode) {
	if (confirm(`Are you sure you want to delete the course "${courseCode}"?`)) {
		fetch(`${document.body.dataset.context}/resource?action=deleteCourse&courseId=${courseId}`, {
			method: 'POST'
		})
			.then(res => res.json())
			.then(data => {
				if (data.status === 'success') {
					alert('Course deleted successfully');
					// Redirect to my-courses.jsp
					window.location.href = `${document.body.dataset.context}/courseDetails`;
				} else {
					alert('Failed to delete course: ' + data.message);
				}
			})
			.catch(err => console.error(err));
	}
}

/**
 * 
 * 
 * search studebnt by enailor their name 
 * 
 * 
 */
// Student Table Search (Name, Email, ID)
document.addEventListener("DOMContentLoaded", () => {
	const searchInput = document.getElementById("studentSearch");
	const tableBody = document.getElementById("studentTableBody");

	if (!searchInput || !tableBody) return; // Safety check

	searchInput.addEventListener("input", function() {
		const filter = this.value.toLowerCase();
		const rows = tableBody.getElementsByTagName("tr");

		for (let i = 0; i < rows.length; i++) {
			const cells = rows[i].getElementsByTagName("td");
			let match = false;

			const studentId = cells[0]?.textContent.toLowerCase() || "";
			const fullName = cells[1]?.textContent.toLowerCase() || "";
			const email = cells[2]?.textContent.toLowerCase() || "";

			if (studentId.includes(filter) || fullName.includes(filter) || email.includes(filter)) {
				match = true;
			}

			rows[i].style.display = match ? "" : "none";
		}
	});
});













/***
 * 
 * 
 * 
 *  add student model to a cource 
 * 
 * 
 * 
 * 
 * 
 * 
 */
document.addEventListener("DOMContentLoaded", () => {
    const addStudentBtn = document.getElementById("addStudentBtn");
    const addStudentModal = document.getElementById("addStudentModal");

    // Open the modal when button is clicked
    addStudentBtn.addEventListener("click", () => {
        addStudentModal.style.display = "flex"; // use flex because modal uses align-items & justify-content
    });

    // Close modal buttons
    document.querySelectorAll(".close-modal, .btn-cancel").forEach(btn => {
        btn.addEventListener("click", () => {
            addStudentModal.style.display = "none";
        });
    });
});

addStudentModal.addEventListener("click", (e) => {
    if (e.target === addStudentModal) {
        addStudentModal.style.display = "none";
    }
});

/**
 * 
 * teacvher fliter student ad add 
 * 
 * 
 */

document.addEventListener("DOMContentLoaded", () => {
    const searchInput = document.getElementById("studentSearchInput");
    const resultsContainer = document.getElementById("studentSearchResults");
    const confirmBtn = document.getElementById("confirmAddStudentBtn");
    let selectedStudentId = null;

    const courseId = document.getElementById("courseId").value;
    const contextPath = window.location.pathname.split('/')[1];

    // Function to clear previous results
    function clearResults() {
        resultsContainer.innerHTML = "";
        resultsContainer.style.display = "none";
        confirmBtn.disabled = true;
        selectedStudentId = null;
    }

    // Create a student card element
    function createStudentCard(student) {
        const card = document.createElement("div");
        card.classList.add("student-card");
        
        card.innerHTML = `
            <div class="student-info">
                <span class="student-name">${student.fullName}</span>
                <span class="student-email">${student.email}</span>
            </div>
        `;

        card.addEventListener("click", () => {
            selectedStudentId = student.studentId;
            confirmBtn.disabled = false;

            // Highlight selected
            Array.from(resultsContainer.children).forEach(c => c.classList.remove("selected"));
            card.classList.add("selected");
        });

        return card;
    }

    // Search students on input
    searchInput.addEventListener("input", async () => {
        const keyword = searchInput.value.trim();
        clearResults();

        if (keyword.length < 2) return;

        try {
            const res = await fetch(`/${contextPath}/searchStudents?courseId=${courseId}&keyword=${encodeURIComponent(keyword)}`);
            
            if (!res.ok) {
                resultsContainer.innerHTML = `<div class="error">Error loading students: ${res.status}</div>`;
                resultsContainer.style.display = "block";
                return;
            }

            const students = await res.json();

            if (students.length === 0) {
                resultsContainer.innerHTML = `<div class="no-results">No students found</div>`;
                resultsContainer.style.display = "block";
                return;
            }

            // Render each student
            students.forEach(student => resultsContainer.appendChild(createStudentCard(student)));
            resultsContainer.style.display = "block";

        } catch (err) {
            console.error("Error loading students:", err);
            resultsContainer.innerHTML = `<div class="error">Error loading students</div>`;
            resultsContainer.style.display = "block";
        }
    });

    // Add student on confirm button click
    confirmBtn.addEventListener("click", async () => {
        if (!selectedStudentId) return;

        try {
            const formData = new URLSearchParams();
			formData.append("action", "addStudentToCourse");
            formData.append("courseId", courseId);
            formData.append("studentId", selectedStudentId);

            const res = await fetch(`/${contextPath}/resource`, {
                method: "POST",
                body: formData
            });

            const result = await res.json();

            if (result.success) {
                alert("Student added successfully!");
                location.reload();
            } else {
                alert(result.message || "Failed to add student.");
            }
        } catch (err) {
            console.error("Error adding student:", err);
            alert("Error adding student.");
        }
    });
});













/***
 * 
 * 
 * 
 * 
 * 
 * teacher add task for student 
 */



document.addEventListener("DOMContentLoaded", () => {
    const addTaskForm = document.getElementById("addTaskForm");
    const taskMessage = document.getElementById("taskMessage");

    if (!addTaskForm) return;

    addTaskForm.addEventListener("submit", function(e) {
        e.preventDefault();
        taskMessage.innerHTML = '';

        const formData = new FormData(addTaskForm);

        fetch(`${window.contextPath}/add-task`, {
            method: 'POST',
            body: formData
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                taskMessage.innerHTML = `<div class="alert alert-success">${data.message}</div>`;
                addTaskForm.reset();
            } else {
                taskMessage.innerHTML = `<div class="alert alert-error">${data.message}</div>`;
            }
        })
        .catch(error => {
            console.error('Error:', error);
            taskMessage.innerHTML = `<div class="alert alert-error">An error occurred. Try again.</div>`;
        });
    });
});



