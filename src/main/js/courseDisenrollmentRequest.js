import {csrfToken} from "./modules/csrf.js";

const courseContainer = document.getElementById('course-container');
const socket = new WebSocket(getWebSocketEndpoint());
socket.onerror = error => {
    console.error('WebSocket error:', error);
};

socket.onclose = () => {
    console.log('WebSocket connection closed');
};

function getWebSocketEndpoint() {
    return 'ws://localhost:8081/ws';
}

function sendNotification(notification) {
    if (socket.readyState === WebSocket.OPEN) {
        socket.send(JSON.stringify(notification));
    } else {
        console.error('WebSocket connection is not open');
    }
}


function sendDisenrollmentRequest(studentId, courseId) {
    const notification = {
        message: 'Disenrollment request',
        studentId: studentId,
        courseId: courseId,
        adminId: 21
    };

    fetch(`/api/students/${studentId}/dis-enrollment/request/${courseId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            ...csrfToken()
        },
        body: JSON.stringify(notification)
    })
        .then(response => {
            if (response.ok) {
                console.log('Disenrollment request sent');
                sendNotification(notification);
            } else {
                console.error('Failed to send disenrollment request');
            }
        })
        .catch(error => {
            console.error('Error sending disenrollment request:', error);
        });
}

function handleDisenrollClick(event) {
    const btn = event.target;
    const card = btn.closest('.card');
    const courseId = card.querySelector('.course-id').textContent;
    const studentId = document.querySelector('.student_ID').innerHTML;

    sendDisenrollmentRequest(studentId, courseId);
}

courseContainer.addEventListener('click', function (event) {
    if (event.target.classList.contains('dis-enrollBtn')) {
        handleDisenrollClick(event);
    }
});



