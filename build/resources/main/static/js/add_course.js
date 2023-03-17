/**
 * @type {HTMLFormElement}
 */
import {csrfToken ,countdown} from "./lib.js";

const form = document.getElementById("addCourseForm");
const courseNameInput = document.getElementById("courseName");
const courseDescriptionInput = document.getElementById("courseDescription");
const submitButton = document.querySelector("#addCourseForm >div > button");
const successMessage = document.getElementById("successMessage");
submitButton.addEventListener("click", trySubmitForm);

function trySubmitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');

    if (formIsValid) {


        fetch('/api/courses', {
            method: "POST",
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                'X-XSRF-TOKEN': csrfToken
            },
            body: JSON.stringify({
                "name": courseNameInput.value,
                "description": courseDescriptionInput.value
            })
        }).then(response => {

            if (response.status === 403) {
                form.reset();
                form.classList.remove('was-validated');
                successMessage.innerHTML = "Failed\nRequest access from your Administration"
                successMessage.style.color = "red"
                successMessage.style.display = "block";
                countdown(successMessage)

            } else if (response.status === 201) {
                form.reset();
                form.classList.remove('was-validated');
                successMessage.innerHTML = "Added Successfully"
                successMessage.style.color = "green"
                successMessage.style.display = "block";
                countdown(successMessage)

            } else {
                successMessage.innerHTML = "Course Name Already Exists"
                successMessage.style.color = "red"
                successMessage.style.display = "block";
                countdown(successMessage)
            }
        });
    }
}

