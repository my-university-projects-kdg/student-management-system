package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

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

    Set<Student> getEnrolledStudentsPerCourse(Long courseId);

    List<Course> searchCourseByNameOrDescription(String value);


    void deleteCourseById(Long courseId);
    void updateCourse(Long id, String name, String description, LocalDate registrationDate);


}
