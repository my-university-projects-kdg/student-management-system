const requestsContainer = document.getElementById('requestsContainer');

requestsContainer.addEventListener('click', function (event) {
    if (event.target.classList.contains('deny-request')) {
        console.log(event)
    }
});
