import {csrfToken} from "./modules/csrf.js";
import {countdown} from "./modules/lib.js";

const studentCourseRequestBtn = document.getElementById('requestNewCourse');

const sendRequest = async (data) => {
    await fetch("/api/courses/course-requests", {
        method: 'POST',
        headers: {
            'Accept': 'Application/json',
            'Content-Type': 'Application/json',
            ...csrfToken()
        },
        body: JSON.stringify(data)
    })
}

const performCourseSearch = async (searchBox, courseList) => {
    searchBox.addEventListener("input", async () => {
        const searchTerm = searchBox.value.trim();
        if (searchTerm && searchTerm.length >= 3) {
            await fetch(`/api/courses/course-request/search?searchValue=${searchTerm}`, {
                headers: {
                    Accept: "application/json",
                    ...csrfToken()
                }
            })
                .then(response => {
                    handleSearchResults(response, courseList)
                });
        } else {
            courseList.innerHTML = "";
        }
    });
}
const handleSearchResults = (response, courseList) => {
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
}
const showMessage = (msgLabel) => {
    msgLabel.style.display = "block"
    msgLabel.innerHTML = "Course Enrollment Request Sent"
    msgLabel.style.color = "green"
}

const handleConfirmation = (selectedCourses, searchBox, courseList, msgLabel) => {
    selectedCourses.forEach(checkbox => {
        const courseId = checkbox.value;
        const courseName = checkbox.nextElementSibling.textContent;
        const data = {
            'studentId': document.querySelector('.student_ID').innerHTML,
            'courseId': courseId
        };
        sendRequest(data)
            .then(() => {
                showMessage(msgLabel, "Course Enrollment Request Sent", "green");
                searchBox.value = "";
                courseList.innerHTML = "";
                countdown(msgLabel);
            });
    });
};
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
    const msgLabel = document.createElement("p")
    msgLabel.style.display = "none"

    performCourseSearch(searchBox, courseList)
        .then(() => {
            confirmButton.addEventListener('click', () => {
                const selectedCourses = document.querySelectorAll('input[name="selectedCourses"]:checked');
                handleConfirmation(selectedCourses, searchBox, courseList, msgLabel);
            });
        });

    modalContent.appendChild(courseList);
    modalContent.appendChild(confirmButton);
    modalContent.appendChild(msgLabel);
    modal.appendChild(modalContent);
    document.body.appendChild(modal);
};
document.addEventListener("DOMContentLoaded", () => {
    studentCourseRequestBtn.addEventListener("click", createCourseRequestModal);
});
