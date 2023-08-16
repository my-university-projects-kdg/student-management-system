package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.exception.CourseNameAlreadyExistsException;
import be.kdg.programming5.repository.CourseRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

/**
 * A service class that provides operations on courses
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 07 07/10/2022
 */
@Service
@Profile("spring-data")
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    /**
     * Constructs a new CourseServiceImpl with the specified CourseRepository
     *
     * @param courseRepository the repository to use for course operations
     */
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * Returns a list of all courses
     *
     * @return a list of all courses
     */
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Returns the course with the specified ID
     *
     * @param courseId the ID of the course to retrieve
     * @return the course with the specified ID
     */
    @Override
//    @Transactional()
    public Course getCourseById(Long courseId) {
        return courseRepository.findCourseByIdAndStudents(courseId);
    }

    /**
     * Returns the course with the specified name
     *
     * @param courseName the name of the course to retrieve
     * @return the course with the specified name
     */
    @Override
    public Course getCourseByName(String courseName) {
        return courseRepository.findCourseByName(courseName);
    }

    /**
     * Adds a new course with the specified name and description
     *
     * @param name        the name of the course to add
     * @param description the description of the course to add
     * @return the newly created course
     */
    @Override
    public Course addCourse(String name, String description) {
        if (courseRepository.existsCourseByName(name)) {
            throw new CourseNameAlreadyExistsException(String.format("Course %s Already Exists", name));
        }
        var course = new Course(name, description);
        courseRepository.save(course);
        return course;
    }


    /**
     * Searches for courses with names or descriptions that contain the specified value
     *
     * @param value the value to search for
     * @return a list of courses that match the search value
     */
    @Override
//    @Transactional()
    public List<Course> searchCourseByNameOrDescription(String value) {
        return courseRepository.findCourseByNameOrDescription(value);
    }

    /**
     * Deletes the course with the specified ID
     *
     * @param courseId the ID of the course to delete
     */
    @Override
    @Transactional
    public void deleteCourseById(Long courseId) {
        courseRepository.removeStudentsFromCourse(courseId);
        courseRepository.deleteCourse(courseId);
    }

    /**
     * Updates the course with the specified ID with the new name and description
     *
     * @param id          the ID of the course to update
     * @param name        the new name of the course
     * @param description the new description of the course
     */
    @Override
    @Transactional
    public void updateCourse(Long id, String name, String description) {
        if(courseRepository.existsCourseByName(name)){
            throw new CourseNameAlreadyExistsException(String.format("Course %s Already Exists", name));

        }
        courseRepository.updateCourse(id, name, description);

    }

    /**
     * Returns a page of courses, with the specified page number and page size
     *
     * @param pageNo the page number to retrieve
     * @return a page of courses
     */
    @Override
    public Page<Course> getCoursesPage(int pageNo) {
        int pageSize = 5;
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return courseRepository.findAll(pageable);
    }

    @Override
    public List<Course> searchCourseByNameOrPartOfCourseName(String searchValue) {
        return courseRepository.findCourseByNameIgnoreCaseOrNameStartingWithIgnoreCase(searchValue ,searchValue);
    }

}
