import {csrfToken} from "./modules/csrf.js";

const allRows = document.querySelectorAll("#coursesTable tbody tr");
const searchResultsRows = document.querySelectorAll("#searchResults tbody tr");
const studentPerCourseAside = document.querySelector("aside");
const tableBodyAside = document.querySelector("#studentsPerCourseAside tbody");
studentPerCourseAside.style.visibility = "hidden";

const handleClick = (event) => {
    if (event.target.tagName.toLowerCase() === "a") {
        return;
    }

    const clickedRow = event.currentTarget;
    const activeRow = document.querySelector("#coursesTable tbody tr.table-active");
    const searchResultsRow = document.querySelector("#searchResults tbody tr.table-active");

    if (activeRow && activeRow !== clickedRow) {
        activeRow.classList.remove("table-active");
    }
    if (searchResultsRow && searchResultsRow !== clickedRow) {
        searchResultsRow.classList.remove("table-active");
    }
    studentPerCourseAside.style.visibility = (activeRow === clickedRow || searchResultsRow === clickedRow)
        ? "hidden"
        : "visible";

    clickedRow.classList.toggle("table-active");
    fetchStudentsPerCourse(clickedRow.id);
};

allRows.forEach((row) => {
    row.addEventListener("click", handleClick);
});

searchResultsRows.forEach((row) => {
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


function removeStudentFromCourse(event) {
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

const handleDisEnrolledBtnClicked = () => {
    const dis_enrollButtons = document.querySelectorAll("#dis-enroll");
    dis_enrollButtons.forEach(btn => {
        btn.addEventListener("click", removeStudentFromCourse);
    });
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
                                    <button  id="dis-enroll" class="btn btn-outline-dark">Disenroll</button>
                                </td>
                           </tr>`;
                    }
                }
            }
        }
    }
}
