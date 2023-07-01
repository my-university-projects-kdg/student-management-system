import {csrfToken} from "./modules/csrf.js";

const courseContainer = document.getElementById('course-container');

function handleDisenrollClick(event) {
    const btn = event.target;
    const card = btn.closest('.card');
    const courseId = card.querySelector('.course-id').textContent;
    const studentId = document.querySelector('.student_ID').innerHTML;
    if (btn.textContent === 'disenroll') {
        sendDisenrollmentRequest(studentId, courseId, card);
    } else if (btn.textContent === 'cancel') {
        const footer = card.querySelector('.card-footer');
        footer.remove();
        btn.textContent = 'disenroll';
    }
}

function displayNotification(card) {
    const footer = document.createElement('div');
    footer.classList.add('card-footer');
    footer.textContent = 'Disenrollment requested';
    card.appendChild(footer);
    const btn = card.querySelector('.dis-enrollBtn');
    btn.textContent = 'cancel';
}

function sendDisenrollmentRequest(studentId, courseId, card) {
    const data = {
        studentId: studentId,
        courseId: courseId,
    };

    fetch(`/api/students/${studentId}/dis-enrollment/request/${courseId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            ...csrfToken()
        },
        body: JSON.stringify(data)
    })
        .then(response => {
            if (response.ok) {
                displayNotification(card);
            } else {
                console.error('Failed to send disenrollment request');
            }
        })
        .catch(error => {
            console.error('Error sending disenrollment request:', error);
        });
}

courseContainer.addEventListener('click', function (event) {
    if (event.target.classList.contains('dis-enrollBtn')) {
        handleDisenrollClick(event);
    }
});