package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 18/10/2022 08:07
 */
public interface CourseService {

    List<Course> getAllCourses();

    Course getCourseById(Long courseId);

    Course getCourseByName(String courseName);

    Course addCourse(String name, String description);


    List<Course> searchCourseByNameOrDescription(String value);


    void deleteCourseById(Long courseId);

    void updateCourse(Long id, String name, String description);


    Page<Course> getCoursesPage(int pageNo);

    List<Course> searchCourseByNameOrPartOfCourseName(String searchValue);
}
