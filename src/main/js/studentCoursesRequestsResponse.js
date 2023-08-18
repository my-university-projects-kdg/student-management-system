import {csrfToken} from "./modules/csrf.js";

const requestsContainer = document.getElementById('requestsContainer');

window.addEventListener('DOMContentLoaded', (event) => {
    fetchRequests();
});

function fetchRequests() {
    fetch('/api/students/course-requests', {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            ...csrfToken()
        }

    })

        .then(response => response.json())
        .then(data => {
            if (data.length === 0) {
                const text = document.createElement('p');
                text.textContent = 'No Request Found';
                requestsContainer.appendChild(text);
            } else {
                populateTable(data)
                const count_requests = document.getElementById('count-requests')
                count_requests.textContent = `Requests(${data.length})`
            }
        })
}

function populateTable(requests) {
    const table = document.createElement('table');
    table.className = 'table';

    const thead = document.createElement('thead');
    const headerRow = document.createElement('tr');
    const headerCell = document.createElement('th');
    headerCell.textContent = 'Request Details';
    headerRow.appendChild(headerCell);
    const actionsCell = document.createElement('th');
    actionsCell.textContent = 'Actions';
    headerRow.appendChild(actionsCell);
    thead.appendChild(headerRow);
    table.appendChild(thead);

    const tbody = document.createElement('tbody');
    requests.forEach(request => {
        const row = document.createElement('tr');
        row.id = `request-${request.studentId}-${request.courseId}`; // Assign unique id to the row
        const detailsCell = document.createElement('td');
        detailsCell.textContent = `Student with ID ${request.studentId} requested to ${request.message} ${request.message === 'enroll' ? 'in' : 'from'} course ${request.courseId}`;
        row.appendChild(detailsCell);

        const actionsCell = document.createElement('td');
        const approveButton = document.createElement('button');
        approveButton.type = 'button';
        approveButton.className = 'btn btn-success ms-2';
        approveButton.textContent = 'Approve';
        approveButton.addEventListener('click', () => handleApproveClick(request.studentId, request.courseId, request.message));

        const denyButton = document.createElement('button');
        denyButton.type = 'button';
        denyButton.className = 'btn btn-danger deny-request ms-2';
        denyButton.textContent = 'Deny';
        actionsCell.appendChild(approveButton);
        actionsCell.appendChild(denyButton);
        denyButton.addEventListener('click', handleDenyClick);

        row.appendChild(actionsCell);
        tbody.appendChild(row);
    });

    table.appendChild(tbody);
    requestsContainer.appendChild(table);
}

// async function handleApproveClick(studentId, courseId, message) {
//     if (message === 'disenroll') {
//         const response = await fetch(`/api/students/${studentId}/dis-enrollment/accept/${courseId}`, {
//             method: 'POST',
//             headers: {
//                 'Accept': 'application/json',
//                 ...csrfToken()
//             }
//         }).then(response => {
//
//             if (response.status === 200)
//                 removeRow(studentId, courseId)
//         })
//     }
//     if (message === 'enroll') {
//         fetch(`/api/students/${studentId}/enrollment/accept/${courseId}`, {
//             method: 'POST',
//             headers: {
//                 'Accept': 'application/json',
//                 ...csrfToken()
//             }
//         }).then(response => {
//             if (response.status === 200)
//                 removeRow(studentId, courseId)
//         })
//     }
// }

async function handleApproveClick(studentId, courseId, message) {
    if (message === 'disenroll') {
        try {
            const response = await fetch(`/api/students/${studentId}/dis-enrollment/accept/${courseId}`, {
                method: 'POST',
                headers: {
                    'Accept': 'application/json',
                    ...csrfToken()
                }
            });

            if (response.status === 200) {
                removeRow(studentId, courseId);
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }

    if (message === 'enroll') {
        try {
            const response = await fetch(`/api/students/${studentId}/enrollment/accept/${courseId}`, {
                method: 'POST',
                headers: {
                    'Accept': 'application/json',
                    ...csrfToken()
                }
            });

            if (response.status === 200) {
                removeRow(studentId, courseId);
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }
}

function removeRow(studentId, courseId) {
    const row = document.getElementById(`request-${studentId}-${courseId}`);
    if (row) {
        row.remove();
    }
}

function handleDenyClick() {
    console.log('denyBtnClick')
}
