package be.kdg.programming5.controllers.api;

import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.CourseStudentService;
import be.kdg.programming5.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/management/students/{studentId}/courses/{courseName}")
public class CourseStudentController {
    private final CourseStudentService courseStudentService;
    private final CourseService courseService;
    private final StudentService studentService;


    @Autowired
    public CourseStudentController(CourseStudentService courseStudentService, CourseService courseService, StudentService studentService) {
        this.courseStudentService = courseStudentService;
        this.courseService = courseService;
        this.studentService = studentService;
    }

    @DeleteMapping
    public ResponseEntity<Void> disEnrollStudentFromCourse(@PathVariable Long studentId, @PathVariable String courseName) {
        var course = courseService.getCourseByName(courseName);
        var student = studentService.getStudentById(studentId);
        if (course != null && student != null) {
            courseStudentService.removeStudentFromCourse(course.getId(), studentId);
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping()
    public ResponseEntity<String> enrollStudentInCourse(@PathVariable Long studentId, @PathVariable Long courseName) {
        var course = courseService.getCourseById(courseName);
        var student = studentService.getStudentById(studentId);
        if (course != null && student != null) {
          courseStudentService.addStudentToCourse(courseName,studentId);
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
