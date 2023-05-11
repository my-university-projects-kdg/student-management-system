import Joi from 'joi';

const loginForm = document.getElementById('loginForm');

loginForm.addEventListener('submit', (event) => {
    event.preventDefault();

    const usernameInput = document.getElementById('floatingUsername');
    const passwordInput = document.getElementById('floatingPassword');

    const schema = Joi.object({
        username: Joi.string().required(),
        password: Joi.string().required()
    });

    const { error } = schema.validate({
        username: usernameInput.value,
        password: passwordInput.value
    });

    if (error) {
        const errorMessage = error.details[0].message;
        console.log(errorMessage);
        return;
    }
    loginForm.submit();
});
