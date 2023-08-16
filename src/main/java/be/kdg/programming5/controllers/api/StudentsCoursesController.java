package be.kdg.programming5.controllers.api;

import be.kdg.programming5.config.security.permission.AdminOnly;
import be.kdg.programming5.config.security.permission.StudentOnly;
import be.kdg.programming5.domain.CourseRequest;
import be.kdg.programming5.service.StudentCourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentsCoursesController {
    private final StudentCourseService studentCourseService;

    public StudentsCoursesController(StudentCourseService studentCourseService) {
        this.studentCourseService = studentCourseService;
    }

    /**
     * Endpoint to remove a student from a course.
     *
     * @param studentId ID of the student to remove from a course.
     * @param courseId  ID of the course from which to remove the student.
     * @return ResponseEntity with an HTTP status code.
     */
    @AdminOnly
    @DeleteMapping("courses/{courseId}/students/{studentId}")
    public ResponseEntity<Void> removeStudentFromCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        if (studentCourseService.existsStudentAndCourse(studentId, courseId)) {
            studentCourseService.removeStudentFromCourse(courseId, studentId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Endpoint to add a student from a course.
     *
     * @param studentId ID of the student to add to a course.
     * @param courseId  ID of the course to add a student to.
     * @return ResponseEntity with an HTTP status code.
     */
    @AdminOnly
    @PostMapping("students/{studentId}/courses/{courseId}")
    public ResponseEntity<Void> addStudentToCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        if (studentCourseService.existsStudentAndCourse(studentId, courseId)) {
            studentCourseService.addStudentToCourse(courseId, studentId);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
