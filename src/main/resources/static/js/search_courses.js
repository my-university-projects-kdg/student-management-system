// import * as lib from './lib.js'
//
const searchInput = document.getElementById("searchValue");
const row1 = document.getElementById("row_1");
const row2 = document.getElementById("row_2");
const search_results = document.getElementById("search_results");
const searchResultsTableBody = search_results.querySelector("tbody");
const searchResultsTableBodyRow = search_results.querySelector("tbody tr");
const row2_Aside = document.querySelector("#row_2 aside")

row2.style.display = "none";
searchInput.addEventListener("input", () => {
    const searchTerm = searchInput.value;
    if (searchTerm && searchTerm.trim().length >= 3) {
        row1.style.display = "none";
        row2.style.display = "flex";
        row2_Aside.style.visibility = "hidden";
        fetch(`/api/courses?searchValue=${searchTerm}`, {
            headers: {
                Accept: "application/json"
            }
        })
            .then(response => {
                if (response.status === 200) {
                    response.json()
                        .then(handleSearchResults);
                }
            })
    } else {
        row1.style.display = "flex";
        row2.style.display = "none";
        document.querySelector("#row_1 aside").style.visibility = "hidden";
    }
});

//
const handleSearchResults = (courses) => {
    searchResultsTableBody.innerHTML = "";
    for (const course of courses) {
        searchResultsTableBody.innerHTML += `
        <tr id="course_${course.id}">
          <td>${course.name}</td>
          <td>${course.description}</td>
        </tr>`;
    }
    for (const row of searchResultsTableBody.children) {
        row.addEventListener("click", (event) =>
            handleSearchTableClicks(event, row,))
    }
}
//
let handleSearchTableClicks = (x) => {
    if (x.target.tagName.toLowerCase() === "a") {
        return;
    }
    const clickedRow = x.currentTarget;
    const active = document.querySelector("#search_results tbody tr.table-active");
    if (active && active !== clickedRow) {
        active.classList.remove("table-active");
    }
    document.querySelector("#row_2 aside").style.visibility = (active === clickedRow) ? "hidden" : "visible";

    clickedRow.classList.toggle("table-active");

    fetchStudentsPerCourse1(clickedRow.id);
}


/**
 * @param {string} rowId
 */
function fetchStudentsPerCourse1(rowId) {
    const courseId = +rowId.substring(rowId.indexOf('_') + 1);
    console.log(courseId);
    fetch(`/api/courses/${courseId}`, {
        headers: {
            Accept: "application/json"
        }
    })
        .then(handleCourseResponse1)
    console.log('Do some other stuff');
}

const handleCourseResponse1 = (response) => {
    if (response.status === 404) {
        alert('Alerts are bad.');
    } else {
        response.json()
            .then(processActualCourseData1)
        console.log("what just happened")

    }
}

const processActualCourseData1 = (course) => {
    for (const c of Object.entries(course).values()) {
        if (c.includes("students")) {
            for (const stud of c.values()) {
                if (typeof (stud) === "object") {
                    document.querySelector("#row_2 aside tbody").innerHTML = "";
                    for (const student of stud) {
                        document.querySelector("#row_2 aside tbody").innerHTML += `
                         <tr>
                              <td>${student.firstName}</td>
                              <td>${student.lastName}</td>
                         </tr>`;
                    }
                }
            }
        }
    }
}

