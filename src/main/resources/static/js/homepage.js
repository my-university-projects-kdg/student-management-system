loginForms = document.getElementById("loginForms")
registrationForms = document.getElementById("registrationForms")
registrationForms.style.display = "none"
document.querySelector('#show_loginForms a').onclick = () => {
    location.url ="/login"
    loginForms.style.display = "block"
    registrationForms.style.display = "none"


}
document.querySelector('#show_registrationForms a').onclick = () => {
    location.url ="/register"
    loginForms.style.display = "none"
    registrationForms.style.display = "block"


}