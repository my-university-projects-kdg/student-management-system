import {Client} from '@stomp/stompjs';

const addHoverEvents = (element, color, isBg) => {
    element.addEventListener('mouseenter', () => {
        isBg === true ?
            element.style.backgroundColor = color :
            element.style.color = color
    });

    element.addEventListener('mouseleave', () => {
        isBg === true ?
            element.style.backgroundColor = '' :
            element.style.color = '';
    });
};
const displayNoMessages = () => {
    const notificationsContainer = document.getElementById('notifications');
    const anyNotificationsDisplayed = notificationsContainer.querySelector('.notification');
    if (!anyNotificationsDisplayed) {
        notificationsContainer.textContent = 'No new notifications';
    }
};

const createCloseButton = (notificationDiv) => {
    const closeBtn = document.createElement('span');
    closeBtn.classList.add('close-btn');
    closeBtn.textContent = 'x';
    addHoverEvents(closeBtn, 'red', false);
    closeBtn.addEventListener('click', () => {
        notificationDiv.remove()
        displayNoMessages()
    });
    return closeBtn;
};

const displayNotification = (notification) => {
    const notificationsContainer = document.getElementById('notifications');
    const notificationDiv = document.createElement('div');
    notificationDiv.classList.add('notification', 'd-flex', 'align-items-center', 'justify-content-between');

    const maxLength = 20;
    const truncatedMessage = notification.message.length > maxLength ?
        notification.message.substring(0, maxLength) + '...' :
        notification.message;

    const messageSpan = document.createElement('span');
    messageSpan.textContent = truncatedMessage;
    messageSpan.classList.add('clickable', 'flex-grow-1', 'me-2');
    messageSpan.addEventListener('click', () => {
        alert(notification.message);
    });
    addHoverEvents(messageSpan, '#f5f5f5', true);

    const closeBtn = createCloseButton(notificationDiv);

    notificationDiv.appendChild(messageSpan);
    notificationDiv.appendChild(closeBtn);
    notificationsContainer.appendChild(notificationDiv);
    return notificationDiv;
};


const setupClient = () => {
    const userId = document.querySelector('.userId').innerHTML;
    client.subscribe(`/user/${userId}/notification`, (message) => {
        const notification = JSON.parse(message.body);
        displayNotification(notification);
    });
    fetch(`/api/notifications/${userId}`)
        .then(response => response.json())
        .then(savedNotifications => {
            if (savedNotifications.length > 0) {
                savedNotifications.forEach(notification => {
                    displayNotification(notification);
                });
            } else {
                displayNoMessages();
            }
        });
};

const client = new Client({
    brokerURL: 'ws://localhost:8081/ws',
    reconnectDelay: 3000,
});

client.onConnect = setupClient;
client.activate();
