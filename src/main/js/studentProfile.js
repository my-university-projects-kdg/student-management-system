import {csrfToken} from "./modules/csrf.js";
import {countdown} from "./modules/lib.js";

const editBtn = document.querySelector('.edit-student-profile-btn')
const cancelBtn = document.querySelector('.student-profile-cancel-btn')
const saveBtn = document.querySelector('.student-profile-save-btn')

function openEditForm() {
    document.getElementById('editFormContainer').style.display = 'block';
    document.getElementById('notificationsContainer').style.display = 'none';
    editBtn.style.display = 'none';
}

function closeEditForm() {
    document.getElementById('editFormContainer').style.display = 'none';
    document.getElementById('notificationsContainer').style.display = 'block';
    editBtn.style.display = 'block';

}

function updateUserDetails(data) {
    const student_name = document.querySelector('.student_name')
    const student_email = document.querySelector('.student_email')
    const messageLabel = document.querySelector('.messageLabel')
    student_email.innerHTML = data.email
    student_name.innerHTML = data.firstName + ' ' + data.lastName
    messageLabel.innerHTML = 'Profile Updated Successfully'
    messageLabel.style.color = "green"
    countdown(messageLabel)
}

function submitForm(event) {
    event.preventDefault();

    const firstnameInput = document.querySelector('#student_firstname_input');
    const lastnameInput = document.querySelector('#student_lastname_input');
    const emailInput = document.querySelector('#student_email_input');
    const genderInput = document.querySelector('#student_gender');
    const birthdate = document.querySelector('#student_dob');
    const data = {
        "firstName": firstnameInput.value,
        "lastName": lastnameInput.value,
        "email": emailInput.value,
        "gender": genderInput.value.toUpperCase(),
        "birthdate": birthdate.value
    };

    const form = document.getElementById('editForm');
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');
    if (formIsValid) {
        const student_id = document.querySelector('.student_ID').innerHTML;
        fetch(`/api/students/${student_id}/profile`, {
            method: "POST",
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                ...csrfToken()
            },
            body: JSON.stringify(data)
        }).then(response => {
            console.log(response.json())
            if (response.status === 200) {
                console.log("Profile updated successfully");
                updateUserDetails(data);
            } else {
                console.error("Failed to update profile");
            }
        }).catch(error => {
            console.error("An error occurred:", error);
        });
        closeEditForm();
    }

}


editBtn.addEventListener('click', openEditForm);
cancelBtn.addEventListener('click', closeEditForm);
saveBtn.addEventListener('click', submitForm);


