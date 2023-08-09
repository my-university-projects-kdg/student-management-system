import {csrfToken} from "./modules/csrf.js";
import {appendNotificationToCard} from "./modules/lib.js";

const courseContainer = document.getElementById('course-container');

function handleDisenrollClick(event) {
    const btn = event.target;
    const card = btn.closest('.card');
    const courseId = card.querySelector('.course-id').textContent;
    const studentId = document.querySelector('.student_ID').innerHTML;
    if (btn.textContent === 'disenroll') {
        sendDisenrollmentRequest(studentId, courseId, card);
    } else if (btn.textContent === 'cancel') {
        cancelDisenrollmentRequest(studentId, courseId, card);
        const footer = card.querySelector('.card-footer');
        footer.remove();
        btn.textContent = 'disenroll';
    }
}

function cancelDisenrollmentRequest(studentId, courseId, card) {
    const data = {
        studentId: studentId,
        courseId: courseId,
    };

    fetch(`/api/students/remove/${studentId}-${courseId}/course-requests`, {
        method: 'DELETE',
        headers: {
            'Content-Type': 'application/json',
            ...csrfToken()
        },
        body: JSON.stringify(data)
    })
        .then(response => {
            if (response.ok) {
                console.log('Disenrollment request canceled');
            } else {
                console.error('Failed to cancel disenrollment request');
            }
        })
        .catch(error => {
            console.error('Error canceling disenrollment request:', error);
        });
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
                appendNotificationToCard(card);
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