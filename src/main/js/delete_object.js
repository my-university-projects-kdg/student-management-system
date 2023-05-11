import {csrfToken} from "./modules/csrf.js";

export const deleteButtons = document.querySelectorAll('.delete-button');

for (const deleteButton of deleteButtons) {
    deleteButton.addEventListener('click', deleteClicked);
}

export function deleteClicked(event) {
    console.log(event)
    const tableRow = event.target.parentNode.parentNode;
    const tableRowId = tableRow.id
    const id = +tableRowId.substring(tableRowId.indexOf('_') + 1);

    fetch(`/api${window.location.pathname}/${id}`, {
        method: 'DELETE',
        ...csrfToken
    })
        .then(handleDeletionResponse)
}


function handleDeletionResponse(response) {
    console.log(response.url)
    if (response.status === 204) {
        const objectId = +response.url.substring(response.url.lastIndexOf('/') + 1);
        const tableRow = document.querySelector(`#object_${objectId}`);
        tableRow.parentNode.removeChild(tableRow);
    }
}
