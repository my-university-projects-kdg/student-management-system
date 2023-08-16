package be.kdg.programming5.controllers.api;

import be.kdg.programming5.config.security.permission.StudentOnly;
import be.kdg.programming5.controllers.api.dtos.*;
import be.kdg.programming5.exception.CourseNameAlreadyExistsException;
import be.kdg.programming5.config.security.permission.AdminOnly;
import be.kdg.programming5.service.CourseRequestService;
import be.kdg.programming5.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * This is a REST API controller for managing courses.
 * The controller is responsible for handling HTTP requests and responses for CRUD (Create, Read, Update, Delete)
 * operations on courses.
 * Created by
 *
 * @author RANSFORD ADDAI
 */
@Slf4j
@RestController
@RequestMapping("/api/courses")
public class CoursesController {
    /**
     * The course service that provides access to course data.
     */
    private final CourseService courseService;

    /**
     * The model mapper for mapping objects to DTOs.
     */
    private final ModelMapper modelMapper;
    private final CourseRequestService courseRequestService;

    public CoursesController(CourseService courseService, ModelMapper modelMapper, CourseRequestService courseRequestService) {
        this.courseService = courseService;
        this.modelMapper = modelMapper;
        this.courseRequestService = courseRequestService;
    }

    /**
     * Searches for courses that match a specified search value.
     *
     * @param searchValue The search value to match.
     * @return A response entity containing a list of matching courses or a NO_CONTENT response if no courses were found.
     */

    @GetMapping("search")
    public ResponseEntity<List<CourseDto>> searchCourses(@RequestParam String searchValue) {
        var courses = courseService.searchCourseByNameOrDescription(searchValue);
        if (courses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(courses.stream().map(course -> new CourseDto(course.getId(),
                            course.getName(), course.getDescription(), course.getRegistrationDate(),
                            course.getStudents().stream().map(student ->
                                            modelMapper.map(student, CourseStudentDto.class))
                                    .collect(Collectors.toSet())))
                    .collect(Collectors.toSet()).stream().toList(),
                    HttpStatus.OK);
        }
    }

    @GetMapping("course-request/search")
    public ResponseEntity<List<CourseRequestSearchDto>> studentCourseRequestSearch(@RequestParam String searchValue) {
        var courses = courseService.searchCourseByNameOrPartOfCourseName(searchValue);
        if (courses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(courses.stream().map(course -> new CourseRequestSearchDto(course.getId(),
                    course.getName())).toList(),
                    HttpStatus.OK);
        }
    }

    /**
     * Retrieves a specific course by its ID.
     *
     * @param courseId The ID of the course to retrieve.
     * @return A response entity containing the retrieved course or a NOT_FOUND response if no course was found.
     */
    @GetMapping("{courseId}")
    public ResponseEntity<CourseDto> getCourse(@PathVariable Long courseId) {
        var course = courseService.getCourseById(courseId);
        if (course == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            var students = course
                    .getStudents()
                    .stream()
                    .map(student -> modelMapper.map(student, CourseStudentDto.class));

            return new ResponseEntity<>(new CourseDto(course.getId(), course.getName(), course.getDescription(),
                    course.getRegistrationDate(), students.collect(Collectors.toSet())), HttpStatus.OK);
        }
    }

    /**
     * Deletes a course by its ID.
     *
     * @param courseId The ID of the course to delete.
     * @return A response entity with a NO_CONTENT status code if the course was deleted,or a NOT_FOUND status code if no course was found.
     */
    @AdminOnly
    @DeleteMapping("{courseId}")
    public ResponseEntity<Void> deleteCourseById(@PathVariable Long courseId) {
        var course = courseService.getCourseById(courseId);
        if (course == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            courseService.deleteCourseById(courseId);
            log.info(String.format("Course Id %d deleted", courseId));
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /**
     * Create a new course
     *
     * @param newCourse Object to create the course.
     * @return ResponseEntity with the newCourseDto object and an HTTP status code.
     */

    @AdminOnly
    @PostMapping()
    public ResponseEntity<NewCourseDto> createNewCourse(@RequestBody @Valid NewCourseDto newCourse) {
        courseService.addCourse(newCourse.getName(), newCourse.getDescription());
        return new ResponseEntity<>(modelMapper.map(newCourse, NewCourseDto.class), HttpStatus.CREATED);
    }

    /**
     * Endpoint to update an existing course.
     *
     * @param courseId      ID of the course to update.
     * @param updatedCourse DTO object representing the updated course.
     * @return ResponseEntity with the updated CourseDto object and an HTTP status code.
     */
    @AdminOnly
    @PatchMapping("{courseId}")
    public ResponseEntity<CourseDto> updateCourse(@PathVariable Long courseId, @RequestBody @Valid CourseDto updatedCourse) {
        var existingCourse = courseService.getCourseById(courseId);
        if (existingCourse == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            existingCourse.setName(updatedCourse.getName());
            existingCourse.setDescription(updatedCourse.getDescription());
            try {
                courseService.updateCourse(existingCourse.getId(), existingCourse.getName(), existingCourse.getDescription());
                log.info(String.format("Course %s has been updated", existingCourse));
                return new ResponseEntity<>(modelMapper.map(updatedCourse, CourseDto.class), HttpStatus.OK);
            } catch (CourseNameAlreadyExistsException c) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        }
    }

    @PostMapping("course-requests")
    @StudentOnly
    public ResponseEntity<?> newCourseRequest(@RequestBody @Valid NewCourseRequest newCourseRequest) {
        var requests = courseRequestService.saveRequest("enroll", newCourseRequest.studentId(), newCourseRequest.courseId());
        return new ResponseEntity<>(requests, HttpStatus.OK);
    }
}

