import {csrfToken} from "./modules/csrf.js";


const courseContainer = document.getElementById('course-container');

function createCourseCard(course) {
    const card = document.createElement('div');
    card.classList.add('card', 'text-center', 'my-5');

    const cardHeader = document.createElement('div');
    cardHeader.classList.add('card-header', 'course-header');
    cardHeader.textContent = course.name;
    cardHeader.style.background = getRandomColor();
    cardHeader.style.fontWeight = 'bold';
    cardHeader.style.fontSize = 'large';
    card.appendChild(cardHeader);

    const cardBody = document.createElement('div');
    cardBody.classList.add('card-body');
    card.appendChild(cardBody);


    const cardTitle = document.createElement('h5');
    cardTitle.classList.add('card-title', 'course-id');
    cardTitle.textContent = course.id;
    cardTitle.style.display = 'none';
    cardBody.appendChild(cardTitle);


    const cardText = document.createElement('h5');
    cardText.classList.add('card-text');
    cardText.textContent = course.description;
    cardBody.appendChild(cardText);

    const dis_enrollBtn = document.createElement('a');
    dis_enrollBtn.classList.add('btn', 'btn-primary', 'dis-enrollBtn');
    dis_enrollBtn.href = '#';
    dis_enrollBtn.textContent = 'disenroll';
    cardBody.appendChild(dis_enrollBtn);

    return card;
}


function handleStudentCourses(data) {
    if (data.length === 0) {
        const cardTitle = document.createElement('h5');
        cardTitle.textContent = "No Courses Found";
        courseContainer.appendChild(cardTitle);
    } else {
        data.forEach(course => {
            const courseCard = createCourseCard(course);
            courseContainer.appendChild(courseCard);
        });
    }
}

function retrieveStudentCourses() {
    const student_id = document.querySelector('.student_ID').innerHTML;

    fetch(`/api/students/${student_id}/enrolled-courses`, {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            ...csrfToken()
        }
    })
        .then(response => response.json())
        .then(data => {
            console.log(data)
            handleStudentCourses(data)
        })
        .catch(error => console.error('Error retrieving student courses:', error));
}

retrieveStudentCourses();

function getRandomColor() {
    let color;
    do {
        color = '#' + Math.floor(Math.random() * 16777215).toString(16);
    } while (isShadeOfWhite(color));
    return color;
}

function isShadeOfWhite(color) {
    const hex = color.slice(1); // Remove the '#' character
    const rgb = parseInt(hex, 16);
    const red = (rgb >> 16) & 255;
    const green = (rgb >> 8) & 255;
    const blue = rgb & 255;
    const brightness = (red + green + blue) / 3;
    return brightness > 223; // Adjust this threshold as needed
}

