const addStudentToCourseBtn = document.querySelectorAll("#addStudentToCourse");
addStudentToCourseBtn.forEach(btn => btn.addEventListener("click", handleAddStudentToCourseBtn))

function handleAddStudentToCourseBtn(event) {
    console.log(addStudentToCourseBtn)
    const activeRow = event.target.parentNode.parentNode;
    const studentId = +activeRow.id.substring(activeRow.id.indexOf('_') + 1)
    window.location = `/students/${studentId}`
}



