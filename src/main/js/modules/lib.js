export const countdown = (element) => {
    setTimeout(function () {
        // element.style.display = "none";
        element.innerHTML = ' '
    }, 5000);
}

export const showAddCourseOrGroupToStudentPage = (studentId) => {
    window.location.href = `/students/${studentId}`
}


export let responseStatus = (response, form, errorLabel) => {
    if (response.status === 403) {
        form.reset();
        form.classList.remove('was-validated');
        errorLabel.innerHTML = "Failed\nRequest access from your Administration"
        errorLabel.style.color = "red"
        errorLabel.style.display = "block";
        countdown(errorLabel)

    } else if (response.status === 201) {
        form.reset();
        form.classList.remove('was-validated');
        errorLabel.innerHTML = "Added Successfully"
        errorLabel.style.color = "green"
        errorLabel.style.display = "block";
        countdown(errorLabel)

    } else {
        errorLabel.innerHTML = "Failed to add Please try again later"
        errorLabel.style.color = "red"
        errorLabel.style.display = "block";
        countdown(errorLabel)
    }
}
export function appendNotificationToCard(card) {
    const footer = document.createElement('div');
    footer.classList.add('card-footer');
    footer.textContent = 'Disenrollment requested';
    card.appendChild(footer)
    const btn = card.querySelector('.dis-enrollBtn');
    btn.textContent = 'cancel';
}