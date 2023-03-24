import {csrfToken, getCookieValue} from "../lib.js";

const editButtons = document.querySelectorAll('.edit-button');
editButtons.forEach(editButton => {
    editButton.addEventListener('click', handleEditClick);
});

function handleEditClick(event) {
    const row = event.target.closest('tr');
    const nameCell = row.querySelector('td:nth-child(1)');
    const descriptionCell = row.querySelector('td:nth-child(2)');
    const deleteButton = row.querySelector('.delete-button');

    deleteButton.style.display = 'none'
    nameCell.contentEditable = true;
    descriptionCell.contentEditable = true;
    nameCell.focus();
    const oldName = nameCell.textContent;
    const oldDescription = descriptionCell.textContent;

    const editButton = event.target;
    const cancelButton = document.createElement('button');
    cancelButton.textContent = 'Cancel';
    deleteButton.insertAdjacentElement('afterend', cancelButton);

    editButton.textContent = 'Save';

    editButton.removeEventListener('click', handleEditClick);
    cancelButton.addEventListener('click', handleCancelClick);
    editButton.addEventListener('click', handleSaveClick);

    const tableRow = event.target.parentNode.parentNode;
    const tableRowId = tableRow.id
    const courseId = +tableRowId.substring(tableRowId.indexOf('_') + 1);


    function handleSaveClick() {
        nameCell.innerHTML = nameCell.textContent;
        descriptionCell.innerHTML = descriptionCell.textContent;
        resetEditButton();
        fetch(`/api/courses/${courseId}`, {
            method: "PATCH",
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                'X-XSRF-TOKEN': csrfToken

            },
            body: JSON.stringify({"name": nameCell.textContent, "description": descriptionCell.textContent})
        })
            .then(response => {
                if (response.status === 204) {
                    handleSaveClick()
                }
            })
    }

    function handleCancelClick() {
        nameCell.innerHTML = oldName;
        descriptionCell.innerHTML = oldDescription;
        resetEditButton();
    }

    function resetEditButton() {
        deleteButton.style.display = 'block'

        editButton.textContent = 'Edit';
        nameCell.contentEditable = false;
        descriptionCell.contentEditable = false;

        cancelButton.remove();
        editButton.removeEventListener('click', handleSaveClick);
        cancelButton.removeEventListener('click', handleCancelClick);
        editButton.addEventListener('click', handleEditClick);
    }

}

