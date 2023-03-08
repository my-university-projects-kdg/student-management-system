/**
 * @type {HTMLFormElement}
 */
import {getCookieValue} from "./lib.js";

const form = document.getElementById("addCourseForm");
const courseNameInput = document.getElementById("courseName");
const courseDescriptionInput = document.getElementById("courseDescription");
const submitButton = document.querySelector("#addCourseForm > button");
const successMessage = document.getElementById("successMessage");
submitButton.addEventListener("click", trySubmitForm);
function trySubmitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');

    if (formIsValid) {
        // Get the CSRF token from a cookie
        const csrfToken = getCookieValue('XSRF-TOKEN');

        fetch('/management/api/courses', {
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
                successMessage.innerHTML = "Request access from your Administration"
                successMessage.style.color = "blue"
                successMessage.style.display = "block";
                setTimeout(function () {
                    successMessage.style.display = "none";
                },5000)

            }
            if (response.status === 201) {
                form.reset();
                form.classList.remove('was-validated');
                successMessage.innerHTML = "Added Successfully"
                successMessage.style.color = "green"
                successMessage.style.display = "block";
                setTimeout(function () {
                    successMessage.style.display = "none";
                }, 5000);
            } else {
                console.log(courseNameInput.value)
                console.log(courseDescriptionInput.value)
            }
        });
    }
}

