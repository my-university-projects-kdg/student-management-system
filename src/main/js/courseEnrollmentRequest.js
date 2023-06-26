
// const socket = new WebSocket('ws://localhost:8081/ws');
//
// const notificationsContainer = document.getElementById('notificationsContainer');
//
// socket.onmessage = (event) => {
//     const notification = JSON.parse(event.data);
//     // Handle the received notification and display it in the UI
//     const notificationElement = document.createElement('div');
//     notificationElement.innerText = notification.message;
//     notificationsContainer.appendChild(notificationElement);
// };
// socket.onopen = function() {
//     console.log('Connected to WebSocket server');
// };
//
// socket.onmessage = function(event) {
//     const message = JSON.parse(event.data);
//     console.log('Received message:', message);
//     // Process the received message as needed
// };
//
// socket.onclose = function(event) {
//     console.log('WebSocket connection closed');
// };
//
// // Sending a message
// function sendMessage(message) {
//     socket.send(JSON.stringify(message));
// }
//
// // Example usage: Sending a message to the server
// const message = {
//     text: 'Hello server!'
// };
// sendMessage(message);
//
