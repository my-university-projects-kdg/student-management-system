// export const getCookieValue = (cookieName) => {
//     const name = cookieName + "=";
//     const cookies = document.cookie.split(';');
//     for (let i = 0; i < cookies.length; i++) {
//         const cookie = cookies[i].trim();
//         if (cookie.indexOf(name) === 0) {
//             console.log(cookie.substring(name.length, cookie.length))
//             return cookie.substring(name.length, cookie.length);
//         }
//     }
// }
// export const csrfToken = getCookieValue('XSRF-TOKEN');

export const countdown = (element) => {
    setTimeout(function () {
        element.style.display = "none";
    }, 5000);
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