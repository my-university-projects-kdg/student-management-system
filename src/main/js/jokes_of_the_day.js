import {csrfToken} from "./modules/csrf.js";

const joke_setup = document.querySelector('.joke_setup')
const joke_punchline = document.querySelector('.joke_punchline')
const joke_btn = document.querySelector('.joke_btn')

const url = `/api/jokes/random`


function generateRandomJoke(URL) {
    fetch(URL, {
        method: 'GET', headers: {
            Accept: "application/json",
            // 'Accept': 'text/plain',
            ...csrfToken()

        }
    }).then(response =>console.log(response.json()));

}

function handleJokesResponse(data) {
    joke_setup.textContent = data;

}

joke_btn.addEventListener('click', () => generateRandomJoke(url));