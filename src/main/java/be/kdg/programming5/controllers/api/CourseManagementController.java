package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.CourseDto;
import be.kdg.programming5.controllers.api.dtos.NewCourseDto;
import be.kdg.programming5.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/management/api/courses")
public class CourseManagementController {
    private final CourseService courseService;

    public CourseManagementController(CourseService courseService) {
        this.courseService = courseService;
    }

    @DeleteMapping("{courseId}")
    @PreAuthorize("hasAuthority('course:write')")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long courseId) {
        var course = courseService.getCourseById(courseId);
        if (course == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            courseService.deleteCourseById(course.getId());
            System.out.printf("Course Id %d deleted", courseId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PostMapping()
    @PreAuthorize("hasAuthority('course:write')")
    public ResponseEntity<NewCourseDto> addNewCourse(@RequestBody @Valid NewCourseDto newCourse) {
        courseService.addCourse(newCourse.getName(), newCourse.getDescription());
        return new ResponseEntity<>(new NewCourseDto(newCourse.getName(),
                newCourse.getDescription()), HttpStatus.CREATED);
    }


    @PutMapping("/{courseId}")
    @PreAuthorize("hasAuthority('course:write')")
    public ResponseEntity<CourseDto> updateCourse(@PathVariable Long courseId, @RequestBody @Valid CourseDto updatedCourse) {
        var existingCourse = courseService.getCourseById(courseId);
        if (existingCourse == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            courseService.updateCourse(updatedCourse.getId(), updatedCourse.getName(), updatedCourse.getDescription());

            return new ResponseEntity<>(new CourseDto(updatedCourse.getId(), updatedCourse.getName(), updatedCourse.getDescription(), updatedCourse.getRegistrationDate(), updatedCourse.getStudents()), HttpStatus.OK);
        }
    }

}
