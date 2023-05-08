/**
 * @type {HTMLFormElement}
 */
import {csrfToken, countdown, responseStatus} from "./lib.js";
import {getCsrfObject} from "./modules/csrf.js";


const form = document.getElementById("addCourseForm");
const courseNameInput = document.getElementById("courseName");
const courseDescriptionInput = document.getElementById("courseDescription");
const submitButton = document.querySelector("#addCourseForm >div > button");
const successMessage = document.getElementById("successMessage");
submitButton.addEventListener("click", submitForm);

function submitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');
    if (formIsValid) {
        fetch('/api/courses', {
            method: "POST", headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                // 'X-XSRF-TOKEN': csrfToken
                ...getCsrfObject()
            },
            body: JSON.stringify({
                "name": courseNameInput.value,
                "description": courseDescriptionInput.value
            })
        }).then(response => {
            responseStatus(response, form, successMessage)


        });
    }
}

