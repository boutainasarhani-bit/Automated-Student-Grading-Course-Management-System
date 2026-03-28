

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








function loadCourseResources(COURSE_ID) {
	fetch(`${document.body.dataset.context}/student/course/resources?action=getCourseResources&courseId=${COURSE_ID}`)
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

                // Preview button
                let previewBtn = '';
                if (r.resourceType === 'link' && r.linkUrl) {
                    previewBtn = `<a href="${r.linkUrl}" target="_blank" class="btn-preview">Open Link</a>`;
                } else if (r.filePath) {
                    previewBtn = `					<button class="btn-view" onclick="previewFile('${r.filePath}', '${r.resourceName}')">View</button>
`;
                }

                tr.innerHTML = `
                    <td>${r.resourceName}</td>
                    <td>${r.resourceType}</td>
                    <td>${r.description || ''}</td>
                    <td>${r.uploadDate || ''}</td>
                    <td>${previewBtn}</td>
                `;
                tbody.appendChild(tr);
            });

        })
        .catch(err => {
            console.error('Error loading resources:', err);
            document.getElementById('resourcesTable').style.display = 'none';
            document.getElementById('resourcesEmptyState').style.display = 'block';
        });
}

// Call on DOM load
document.addEventListener('DOMContentLoaded', () => loadCourseResources(COURSE_ID));


function previewFile(filePath, fileName, resourceType, resourceLink) {
    const modal = document.getElementById('slidePreviewModal');
    const modalTitle = document.getElementById('slidePreviewTitle');
    const modalBody = document.getElementById('slidePreviewBody');

    modalTitle.textContent = fileName;
    modalBody.innerHTML = '';

    const context = document.body.dataset.context;
    const fullPath = resourceType === 'link' && resourceLink ? resourceLink : context + "/" + filePath;

    if (resourceType === 'link' && resourceLink) {
        modalBody.innerHTML = `<p><a href="${fullPath}" target="_blank">Open link: ${fileName}</a></p>`;
    } else {
        const ext = filePath.split('.').pop().toLowerCase();

        if (ext === 'pdf') {
            modalBody.innerHTML = `<iframe src="${fullPath}" style="width:100%; height:80vh;" frameborder="0"></iframe>`;
        } else if (['png','jpg','jpeg','gif','webp'].includes(ext)) {
            modalBody.innerHTML = `<img src="${fullPath}" style="width:100%; max-height:80vh; object-fit:contain;">`;
        } else if (['mp4','webm'].includes(ext)) {
            modalBody.innerHTML = `<video controls style="width:100%; max-height:60vh;"><source src="${fullPath}">Your browser does not support video.</video>`;
        } else if (['ppt','pptx','doc','docx'].includes(ext)) {
            modalBody.innerHTML = `<p>Cannot Preview not available for this file type at the moment please use the link to download we working on bringing back the preview for ppt and words document thanks for your understanding for any more infromation pls contact us. <a href="${fullPath}" target="_blank">Download ${fileName}</a></p>`;
        } else {
            modalBody.innerHTML = `<p>Preview not available for this file type at the moment please use the link to download we working on bringing back the preview for ppt and words document thanks for your understanding.. <a href="${fullPath}" target="_blank">Download ${fileName}</a></p>`;
        }
    }

    modal.style.display = "flex"; 
}

function closeSlidePreview() {
    const modal = document.getElementById("slidePreviewModal");
    modal.style.display = "none";
    document.getElementById("slidePreviewBody").innerHTML = "";
}


