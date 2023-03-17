package be.kdg.programming5.controllers.api;

import be.kdg.programming5.security.AdminOnly;
import be.kdg.programming5.service.StudentCourseService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentsCoursesController {
    private final StudentCourseService studentCourseService;
    private final ModelMapper modelMapper;

    @Autowired
    public StudentsCoursesController(StudentCourseService studentCourseService, ModelMapper modelMapper) {
        this.studentCourseService = studentCourseService;
        this.modelMapper = modelMapper;
    }

    /**
     * Endpoint to remove a student from a course.
     *
     * @param studentId ID of the student to remove from a course.
     * @param courseId  ID of the course from which to remove the student.
     * @return ResponseEntity with an HTTP status code.
     */
    @AdminOnly
    @DeleteMapping("/courses/{courseId}/students/{studentId}")
    public ResponseEntity<Void> removeStudentFromCourse(@PathVariable Long studentId, @PathVariable Long courseId) {

//            return new ResponseEntity<>(HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
//        }
        return null;
    }

}