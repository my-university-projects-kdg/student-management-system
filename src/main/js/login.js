import Joi from 'joi';

const usernameInput = document.getElementById('username');
const passwordInput = document.getElementById('password');
const loginForm = document.getElementById('loginForms');

loginForm.addEventListener('submit', (event) => {
    event.preventDefault();
    const schema = Joi.object({
        username: Joi.string().required().label('Username'),
        password: Joi.string().required().label('Password')
    });

    const {error} = schema.validate({
        username: usernameInput.value,
        password: passwordInput.value
    });

    clearErrorMessages();

    if (error) {
        const errorMessage = error.details[0].message;
        displayErrorMessage(errorMessage);
        return;
    }
    loginForm.submit();
});

function clearErrorMessages() {
    const errorMessages = document.getElementsByClassName('error-message');
    while (errorMessages.length > 0) {
        errorMessages[0].remove();
    }
}

function displayErrorMessage(message) {
    const errorMessage = document.createElement('p');
    errorMessage.classList.add('error-message');
    errorMessage.textContent = message;
    errorMessage.style.color = 'red';
    const errorElement = document.querySelector(".errorElement")
    errorElement.appendChild(errorMessage);
}