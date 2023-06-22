import {updateStudentCourses, updateStudentGroup} from "./removeStudentFromGroupOrCourse.js";
import {csrfToken} from "./modules/csrf.js";

const enrolledStudentBtn = document.querySelector('#enroll')
const joinGroupBtn = document.querySelector('#join-group')
const studentId = document.querySelector('#student-id').innerHTML
let selectedOption
let selectedOptionId

enrolledStudentBtn.addEventListener('click', () => {
    selectedOption = document.querySelector('select[name="courses"] option:checked');
    selectedOptionId = selectedOption.id;
    console.log('enrolledStudentBtn group button clicked');

    addStudentToCourseOrGroup(+studentId, selectedOptionId, true);

});

joinGroupBtn.addEventListener('click', () => {
    selectedOption = document.querySelector('select[name="groups"] option:checked');
    selectedOptionId = selectedOption.id;
    console.log('Join group button clicked');
    addStudentToCourseOrGroup(+studentId, selectedOptionId, false);
});


const addStudentToCourseOrGroup = (studentId, courseIdOrGroupId, isCourse) => {
    const url = isCourse ? `/api/students/${studentId}/courses/${courseIdOrGroupId}` : `/api/students/${studentId}/groups/${courseIdOrGroupId}`;
    fetch(url, {
        method: "POST",
        headers: {
            Accept: "application/json",
            ...csrfToken()
        }
    })
        .then(response => {
            if (response.status === 201) {
                console.log("Student added to " + (isCourse ? "Course" : "Group"));
                if (isCourse) {
                    updateStudentCourses(studentId)
                }
                if (!isCourse) {
                    updateStudentGroup(studentId)
                } else if (response.status === 404) {
                    console.log("Course or Group not found");
                } else {
                    console.log("Error adding student to " + (isCourse ? "Course" : "Group"));
                }
            }
        })
        .catch(error => console.error("Error removing student from " + (isCourse ? "Course" : "Group") + ":", error));
}


