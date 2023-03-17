export const deleteButtons = document.querySelectorAll('.delete-button');

for (const deleteButton of deleteButtons) {
    deleteButton.addEventListener('click', deleteClicked);
}

export function deleteClicked(event) {
    console.log(event)
    const tableRow = event.target.parentNode.parentNode;
    const tableRowId = tableRow.id
    const courseId = +tableRowId.substring(tableRowId.indexOf('_') + 1);

    fetch(`/api/courses/${courseId}`, {
        method: 'DELETE'
    })
        .then(handleDeletionResponse)
}


function handleDeletionResponse(response) {
    if (response.status === 204) {
        const courseId = +response.url.substring(response.url.lastIndexOf('/') + 1);
        const tableRow = document.querySelector(`#course_${courseId}`);
        tableRow.parentNode.removeChild(tableRow);
    }
}
