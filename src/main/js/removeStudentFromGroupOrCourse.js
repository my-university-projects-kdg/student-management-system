import {csrfToken} from "./modules/csrf.js";

const disEnrolledStudentBtn = document.querySelector('#dis-enroll')
const leaveGroupBtn = document.querySelector('#leave-group')
const studentId = document.querySelector('#student-id').innerHTML
let selectedOption
let selectedOptionId

disEnrolledStudentBtn.addEventListener('click', () => {
    selectedOption = document.querySelector('select[name="courses"] option:checked');
    selectedOptionId = selectedOption.id;

    removeStudentGroupOrCourse(+studentId, selectedOptionId, true);


});

leaveGroupBtn.addEventListener('click', () => {
    selectedOption = document.querySelector('select[name="groups"] option:checked');
    selectedOptionId = selectedOption.id;
    console.log('Leave group button clicked');
    removeStudentGroupOrCourse(+studentId, selectedOptionId, false);
});


const removeStudentGroupOrCourse = (studentId, courseIdOrGroupId, isCourse) => {
    const url = isCourse ? `/api/courses/${courseIdOrGroupId}/students/${studentId}` : `/api/groups/${courseIdOrGroupId}/students/${studentId}`;
    fetch(url, {
        method: "DELETE",
        headers: {
            Accept: "application/json",
            ...csrfToken()
        }
    })
        .then(response => {
            if (response.status === 204) {
                console.log("Student removed from " + (isCourse ? "Course" : "Group"));

                if (isCourse) {
                    updateStudentCourses(studentId)
                }
                if (!isCourse) {
                    updateStudentGroup(studentId)
                }
            }
        })
        .catch(error => console.error("Error removing student from " + (isCourse ? "Course" : "Group") + ":", error));
}


export const updateStudentCourses = (studentId) => {
    fetch(`/api/students/${studentId}/enrolled-courses`, {
        headers: {
            'Accept': "application/json",
            ...csrfToken()
        }
    })
        .then(response => {
            if (response.status === 200) {
                response.json()
                    .then(data => handleStudentCourses(data))
            }
        })

}
export const handleStudentCourses = (data) => {
    console.log(data)
    const enrolledCourses = document.querySelector('#enrolled-courses');
    enrolledCourses.innerHTML = '';
    data.forEach(course => {
        console.log(data.name)
        enrolledCourses.innerHTML += ` <li>${course.name}</li>`;
    })
}
updateStudentCourses(studentId);

export const updateStudentGroup = (studentId) => {
    fetch(`/api/students/${studentId}/group`, {
        headers: {
            'Accept': "application/json",
            ...csrfToken()
        }
    })
        .then(response => {
            if (response.status === 200) {
                response.json()
                    .then(data => console.log(data))
            }
        })
}

