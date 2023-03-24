import {countdown, csrfToken} from '../lib.js';

const firstname = document.getElementById('firstname')
const lastname = document.getElementById('lastname')
const email = document.getElementById('email')
const dob = document.getElementById('dob')
const username = document.getElementById('username')
const password = document.getElementById('password')
const submit_button = document.getElementById('submit-button')
const reset_button = document.getElementById('submit-button')
const form = document.getElementById('registrationForms')
const successMessage = document.getElementById("successMessage");
reset_button.addEventListener('click', reset_button.reset);
submit_button.addEventListener('click', submitForm);
const gender = document.getElementById('gender')



function submitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');

    if (formIsValid) {
        fetch(`/api/students`, {
            method: 'POST',
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                'X-XSRF-TOKEN': csrfToken
            },
            body: JSON.stringify({
                'firstName': firstname.value,
                'lastName': lastname.value,
                'email': email.value,
                'birthdate': dob.value,
                'gender': gender.value,
                'username': username.value,
                'password': password.value
            })
        }).then(response => {
            if (response.ok) {
                form.reset();
                successMessage.innerHTML = "Created"
                successMessage.style.color = "Green"
                successMessage.style.display = "block";
                countdown(successMessage)
            } else {
                alert('There was a problem submitting the form');
            }
        })
    }
}
