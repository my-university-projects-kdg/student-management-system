package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.*;
import be.kdg.programming5.service.CourseService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CoursesController {

    private final CourseService courseService;
    private final ModelMapper modelMapper;

    @Autowired
    public CoursesController(CourseService courseService, ModelMapper modelMapper) {
        this.courseService = courseService;
        this.modelMapper = modelMapper;
    }


    @GetMapping()
    public ResponseEntity<List<CourseDto>> searchCourses(@RequestParam String searchValue) {
        var courses = courseService.searchCourseByNameOrDescription(searchValue);
        if (courses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            System.out.println(courses);
            return new ResponseEntity<>(courses.stream().map(course -> new CourseDto(course.getId(),
                    course.getName(), course.getDescription(), course.getRegistrationDate(),
                    course.getStudents().stream().map(student ->
                                    new CourseStudentDto(student.getId(), student.getFirstName(), student.getLastName(),
                                            student.getGender(), student.getBirthdate(), student.getEmail()))
                            .collect(Collectors.toSet()))).collect(Collectors.toSet()).stream().toList(), HttpStatus.OK);

        }
    }

    @GetMapping("{courseId}")
    public ResponseEntity<CourseDto> getCourse(@PathVariable Long courseId) {
        var course = courseService.getCourseById(courseId);
        if (course == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            var students = course.getStudents().stream().map(student ->
                    new CourseStudentDto(student.getId(), student.getFirstName(), student.getLastName(),
                            student.getGender(), student.getBirthdate(), student.getEmail())).collect(Collectors.toSet());

            return new ResponseEntity<>(new CourseDto(course.getId(), course.getName(), course.getDescription(),
                    course.getRegistrationDate(), students), HttpStatus.OK);
        }
    }

}