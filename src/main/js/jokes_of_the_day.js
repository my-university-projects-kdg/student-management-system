const joke_setup = document.getElementById('joke_quote')
const joke_punchline = document.querySelector('.joke_punchline')
const joke_btn = document.querySelector('.joke_btn')

// const url = `/api/jokes/random`
const url = `https://icanhazdadjoke.com/`


const generateRandomJoke = async (URL) => {
    const response = await fetch(URL, {
        method: 'GET',
        headers: {
            Accept: "application/json",
        }
    })
    const data = await response.json()
    handleJokesResponse(data)
}

const handleJokesResponse = (data) => {
    const {joke} = data
    joke_setup.textContent = joke;
}

joke_btn.addEventListener('click', () => generateRandomJoke(url));
