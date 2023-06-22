import {csrfToken} from "./modules/csrf.js";

const searchInput = document.getElementById("searchValue");
const allRows = document.querySelectorAll("tbody tr");

searchInput.addEventListener("input", () => {
    const searchTerm = searchInput.value;
    if (searchTerm && searchTerm.trim().length >= 3) {
        fetch(`/api${window.location.pathname}/search?searchValue=${searchTerm}`, {
            headers: {
                Accept: "application/json",
                ...csrfToken()
            }
        })
            .then(response => {
                if (response.status === 200) {
                    response.json()
                        .then((data) => {
                            handleSearchResults(searchTerm, data)
                        })
                }
            })
    }
});

function handleSearchResults(searchTerm) {
    allRows.forEach(row => {
        if (row.innerText.toLowerCase().includes(searchTerm.toLowerCase())) {
            row.classList.remove('visually-hidden')
        } else {
            row.classList.add('visually-hidden')
        }
    })
}

