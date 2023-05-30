/**
 * @type {HTMLFormElement}
 */
import {countdown, responseStatus} from "./modules/lib.js";
import {csrfToken} from "./modules/csrf.js";
import {handleRequest} from "./modules/handle_request.js";


const form = document.getElementById("addCourseForm");
const courseNameInput = document.getElementById("courseName");
const courseDescriptionInput = document.getElementById("courseDescription");
const submitButton = document.querySelector("#addCourseForm >div > button");
const successMessage = document.getElementById("successMessage");

const data = {
    "name": courseNameInput.value,
    "description": courseDescriptionInput.value
}
const url = `/api/courses`
const method = "POST"


submitButton.addEventListener("click", submitForm);


function submitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');
    if (formIsValid) {
        fetch('/api/courses', {
            method: "POST", headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                ...csrfToken()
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
