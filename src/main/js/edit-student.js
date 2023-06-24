import {csrfToken} from "./modules/csrf.js";
import {responseStatus} from "./modules/lib.js";

const editBtn = document.querySelector('.edit-student-profile-btn')
const cancelBtn = document.querySelector('.student-profile-cancel-btn')
const saveBtn = document.querySelector('.student-profile-save-btn')

function openEditForm() {
    // Get the current student info
    const firstNameElement = document.querySelector('.student_firstname');
    const lastNameElement = document.querySelector('.student_lastname');
    const emailElement = document.querySelector('.student_email');
    const genderElement = document.querySelector('.student_gender');
    //
    // Populate the form fields with the current student info
    document.getElementById('firstName').value = firstNameElement.textContent;
    document.getElementById('lastName').value = lastNameElement.textContent;
    document.getElementById('email').value = emailElement.textContent;
    document.getElementById('gender').value = genderElement.textContent;

    // Show the edit form
    document.getElementById('editFormContainer').style.display = 'block';
    editBtn.style.display = 'none';

}

function closeEditForm() {
    document.getElementById('editFormContainer').style.display = 'none';
    editBtn.style.display = 'block';
}

function submitForm(event) {
    event.preventDefault();
    const newFirstName = document.getElementById('.firstName').value;
    const newLastName = document.getElementById('lastName').value;
    const newEmail = document.getElementById('email').value;
    const newGender = document.getElementById('gender').value;

    // Update the student info display with the new values
    const form = document.getElementById('editForm').value;
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');
    if (formIsValid) {
        const student_id = document.querySelector('.student_ID').innerHTML
        fetch(`/api/students/${student_id}/profile`, {
            method: "POST", headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                ...csrfToken()
            },
            body: JSON.stringify({
                "firstname": newFirstName,
                "lastname": newLastName
            })
        }).then(response => {
            responseStatus(response, form, successMessage)
        });
    }


// Close the edit form
// closeEditForm();
}

editBtn.addEventListener('click', () => openEditForm())
cancelBtn.addEventListener('click', () => closeEditForm())
saveBtn.addEventListener('click', () => submitForm())
