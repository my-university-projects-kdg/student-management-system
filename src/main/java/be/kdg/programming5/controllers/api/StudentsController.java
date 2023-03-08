package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.CourseStudentDto;
import be.kdg.programming5.controllers.api.dtos.StudentCoursesDto;
import be.kdg.programming5.controllers.api.dtos.StudentDto;
import be.kdg.programming5.controllers.api.dtos.StudentGroupDto;
import be.kdg.programming5.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class StudentsController {
    StudentService studentService;

    public StudentsController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<StudentDto> retrieveStudent(@PathVariable Long studentId) {
        var student = studentService.getStudentById(studentId);
        if (student != null) {
            return new ResponseEntity<>(new StudentDto(student.getId(), student.getFirstName(), student.getLastName(),
                    student.getGender(), student.getBirthdate(), student.getEmail(),
                    new StudentGroupDto(student.getGroup().getId(), student.getGroup().getName(),
                            student.getGroup().getSeats()),
                    student.getCourses().stream().map(course -> new StudentCoursesDto(course.getId(), course.getName(),
                            course.getDescription(), course.getRegistrationDate())).collect(Collectors.toSet())), HttpStatus.OK);
        } else return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }


}
