import {csrfToken} from "./modules/csrf.js";

const studentCourseRequestBtn = document.getElementById('requestNewCourse');

function sendRequest(data) {
    // fetch("/api/courses/course-requests")
    console.log(data)

}

const createCourseRequestModal = () => {
    const modal = document.createElement('div');
    modal.classList.add('modal', 'd-flex', 'align-items-center', 'justify-content-center');
    modal.style.display = 'block';
    modal.id = 'courseRequestModal';

    const modalContent = document.createElement('div');
    modalContent.classList.add('modal-content');
    modalContent.style.width = '500px';

    const closeButton = document.createElement('button');
    closeButton.classList.add('modal-close-btn', 'mr-3');
    closeButton.textContent = 'x';
    closeButton.style.color = "red"
    closeButton.addEventListener('click', () => {
        modal.remove();
    });
    modalContent.appendChild(closeButton);

    const searchBox = document.createElement('input');
    searchBox.type = 'text';
    searchBox.placeholder = 'Search for courses';
    searchBox.classList.add('modal-search-box');
    modalContent.appendChild(searchBox);

    const courseList = document.createElement('ul');
    courseList.classList.add('modal-course-list');

    const confirmButton = document.createElement('button');
    confirmButton.textContent = 'Confirm Request';
    confirmButton.classList.add('modal-confirm-button');

    searchBox.addEventListener("input", () => {
        const searchTerm = searchBox.value.trim();
        if (searchTerm && searchTerm.length >= 3) {
            fetch(`/api/courses/course-request/search?searchValue=${searchTerm}`, {
                headers: {
                    Accept: "application/json",
                    ...csrfToken()
                }
            })
                .then(response => {
                    if (response.status === 200) {
                        response.json()
                            .then((data) => {
                                courseList.innerHTML = "";
                                data.forEach(course => {
                                    const listItem = document.createElement('li');
                                    const checkbox = document.createElement('input');
                                    checkbox.type = "checkbox";
                                    checkbox.name = "selectedCourses";
                                    checkbox.value = course.id;
                                    checkbox.classList.add('me-3');
                                    const courseNameLabel = document.createElement('label');
                                    courseNameLabel.textContent = course.name;
                                    listItem.appendChild(checkbox);
                                    listItem.appendChild(courseNameLabel);

                                    courseList.appendChild(listItem);
                                });
                            });
                    }
                });
        } else {
            courseList.innerHTML = "";
        }
    });

    confirmButton.addEventListener('click', () => {
        const selectedCourses = document.querySelectorAll('input[name="selectedCourses"]:checked');



        selectedCourses.forEach(checkbox => {
            const courseId = checkbox.value;
            const courseName = checkbox.nextElementSibling.textContent;
            // console.log(`Selected Course - ID: ${courseId}, Name: ${courseName}`);
           const data ={
               'studentId':document.querySelector('.student_ID').innerHTML,
               'courseId' :courseId

           }
            sendRequest(data)
        });
    });

    modalContent.appendChild(courseList);
    modalContent.appendChild(confirmButton);
    modal.appendChild(modalContent);
    document.body.appendChild(modal);
};

document.addEventListener("DOMContentLoaded", () => {
    studentCourseRequestBtn.addEventListener("click", createCourseRequestModal);
});
