import {showAddCourseOrGroupToStudentPage} from "./modules/lib.js";

const addStudentToCourseBtn = document.querySelectorAll("#add-student-to-course");
const addStudentToGroupBtn = document.querySelectorAll(".add-student-to-group");


function handleAddStudentToCourseBtn(event) {
    console.log(addStudentToCourseBtn)
    const activeRow = event.target.parentNode.parentNode;
    const studentId = +activeRow.id.substring(activeRow.id.indexOf('_') + 1)
       showAddCourseOrGroupToStudentPage(studentId)
}

addStudentToCourseBtn.forEach(btn => btn.addEventListener("click", handleAddStudentToCourseBtn))
addStudentToGroupBtn.forEach(btn => btn.addEventListener("click", handleAddStudentToCourseBtn))