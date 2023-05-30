/**
 * @type {HTMLFormElement}
 */
import {csrfToken} from "./modules/csrf.js";
import {responseStatus} from "./modules/lib.js";

const form = document.getElementById("addGroupForm");
const groupNameInput = document.getElementById("group_name");
const seatInput = document.getElementById("seat");
const successMessage = document.getElementById("log-message");

document.querySelector("#addGroupForm >div > button").addEventListener("click", submitForm);

function submitForm() {
    const formIsValid = form.checkValidity();
    form.classList.add('was-validated');
    if (formIsValid) {
        fetch('/api/groups', {
            method: "POST", headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                ...csrfToken()
            },
            body: JSON.stringify({
                'name': groupNameInput.value,
                'seats': seatInput.value
            })
        }).then(response => {
            responseStatus(response, form, successMessage)
        });
    }
}
