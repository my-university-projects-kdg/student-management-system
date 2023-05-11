import {csrfToken} from "./modules/csrf.js";

export const handleDisEnrolledBtnClicked = () => {
    const dis_enrollButtons = document.querySelectorAll("#dis-enroll");
    dis_enrollButtons.forEach(btn => {
        btn.addEventListener("click", removeStudentFromCourse);
    });
}

export function removeStudentFromCourse(event) {
    const studentActiveRow = event.target.parentNode.parentNode;
    const studentId = +studentActiveRow.id.substring(studentActiveRow.id.indexOf('_') + 1)
    const activeRow = document.querySelector("#coursesTable tbody tr.table-active");
    const courseId = +activeRow.id.substring(activeRow.id.indexOf('_') + 1);


    fetch(`/api/courses/${courseId}/students/${studentId}`, {
        method: "DELETE",
        headers: {
            Accept: "application/json",
                ...csrfToken()
        }
    })
        .then(response => {
            console.log(response)
            if (response.status === 204) {
                studentActiveRow.remove()
            } else {
                alert("Permission Denied");
            }
        });
}