// Select all form inputs
const formInputs = document.querySelectorAll('input, select');

// Loop through each input
formInputs.forEach(input => {
    // Add event listener for input blur
    input.addEventListener('blur', () => {
        // Get the input's value and validation requirements
        const value = input.value.trim();
        const validation = input.getAttribute('data-validation');

        // Define error messages
        const errors = {
            required: 'This field is required',
            email: 'Please enter a valid email address',
            password: 'Please enter a valid password',
            username: 'Please enter a valid username',
            date: 'Please enter a valid date',
            select: 'Please make a selection'
        };

        // Clear any previous error message
        const errorEl = input.parentElement.querySelector('.error-message');
        if (errorEl) {
            errorEl.remove();
        }

        // Validate the input
        const errorMessage = validateInput(value, validation, errors);
        if (errorMessage) {
            showError(input, errorMessage);
        } else {
            showSuccess(input);
        }
    });
});

// Function to validate an input
function validateInput(value, validation, errors) {
    switch (validation) {
        case 'required':
            return value ? null : errors.required;
        case 'email':
            return validateEmail(value) ? null : errors.email;
        case 'password':
            return validatePassword(value) ? null : errors.password;
        case 'username':
            return validateUsername(value) ? null : errors.username;
        case 'date':
            return validateDate(value) ? null : errors.date;
        case 'select':
            return value ? null : errors.select;
        default:
            return null;
    }
}

// Function to show an error message
function showError(input, errorMessage) {
    const errorEl = document.createElement('p');
    errorEl.classList.add('error-message');
    errorEl.textContent = errorMessage;
    input.classList.add('is-invalid');
    input.parentElement.appendChild(errorEl);
    errorEl.classList.add('invalid-feedback');
    errorEl.style.color = 'red';
}

// Function to show a success message
function showSuccess(input) {
    input.classList.remove('is-invalid');
}

// Email validation function
function validateEmail(email) {
    const re = /\S+@\S+\.\S+/;
    return re.test(email);
}

// Password validation function
function validatePassword(password) {
    const re = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])[0-9a-zA-Z]{8,}$/;
    return re.test(password);
}

// Username validation function
function validateUsername(username) {
    const re = /^[a-zA-Z0-9]{4,}$/;
    return re.test(username);
}

// Date validation function
function validateDate(date) {
    const re = /^\d{4}-\d{2}-\d{2}$/;
    return re.test(date);
}
