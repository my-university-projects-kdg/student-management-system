export const getCookieValue = (cookieName) => {
    const name = cookieName + "=";
    const cookies = document.cookie.split(';');
    for (let i = 0; i < cookies.length; i++) {
        const cookie = cookies[i].trim();
        if (cookie.indexOf(name) === 0) {
            console.log(cookie.substring(name.length, cookie.length))
            return cookie.substring(name.length, cookie.length);
        }
    }
}

export const countdown = (element) => {
    setTimeout(function () {
        element.style.display = "none";
    }, 5000);
}

export const csrfToken = getCookieValue('XSRF-TOKEN');
