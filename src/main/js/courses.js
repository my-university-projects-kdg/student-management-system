import {handleDisEnrolledBtnClicked} from "./removeStudentFromCourse.js";
import {csrfToken} from "./modules/csrf.js";

const allRows = document.querySelectorAll("#coursesTable tbody tr");
const studentPerCourseAside = document.querySelector("aside");
const tableBodyAside = document.querySelector("#studentsPerCourseAside tbody");
studentPerCourseAside.style.visibility = "hidden";

let handleClick = (event) => {
    if (event.target.tagName.toLowerCase() === "a") {
        return;
    }
    const clickedRow = event.currentTarget;
    const activeRow = document.querySelector("#coursesTable tbody tr.table-active");
    if (activeRow && activeRow !== clickedRow) {
        activeRow.classList.remove("table-active");
    }
    studentPerCourseAside.style.visibility = (activeRow === clickedRow) ? "hidden" : "visible";
    clickedRow.classList.toggle("table-active");
    fetchStudentsPerCourse(clickedRow.id);
}

allRows.forEach(row => {
    row.addEventListener("click", handleClick);
});

/**
 * @param {string} rowId
 */
function fetchStudentsPerCourse(rowId) {
    const courseId = +rowId.substring(rowId.indexOf('_') + 1);

    fetch(`/api/courses/${courseId}`, {
        headers: {
            Accept: "application/json",
            ...csrfToken()
        }
    })
        .then(handleCourseResponse)
}

function handleCourseResponse(response) {
    if (response.status === 404) {
        window.location.href = "/404";
    } else {
        response.json()
            .then(processActualCourseData)
            .then(handleDisEnrolledBtnClicked)
    }
}

function processActualCourseData(course) {
    for (const c of Object.entries(course).values()) {
        if (c.includes("students")) {
            for (const students of c.values()) {
                if (typeof (students) === "object") {
                    tableBodyAside.innerHTML = ""
                    for (const student of students) {
                        tableBodyAside.innerHTML += `
                           <tr id=object_${student.id}>
                             <td>${student.firstName}</td>
                             <td>${student.lastName}</td>
                                <td sec:authorize="hasRole('ROLE_ADMIN')">
                                    <button id="dis-enroll" class="btn btn-outline-dark">Disenroll</button>
                                </td>
                           </tr>`;
                    }
                }
            }
        }
    }
}
