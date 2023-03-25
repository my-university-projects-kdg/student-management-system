package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.repository.CourseRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Profile("service-test")
@AutoConfigureMockMvc(addFilters = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseServiceTest {
    @Autowired
    private CourseService courseService;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private StudentService studentService;
    @BeforeAll
    void setup() {
        var course1 = new Course("Artificial Intelligence Ethics", "Introduction to Bias/Fairness/Transparency/Accountability");
        var course2 = new Course("Web Development 101", "Get started with web development and learn HTML, CSS, and JavaScript.");
        var course3 = new Course("Introduction to Programming", "Learn the basics of programming with this introductory course.");
        var course4 = new Course("Machine Learning with Python", "Learn how to build and train machine learning models using Python.");
        var course5 = new Course("General Science", "Learn advanced programming concepts");


        List<Course> courses = new ArrayList<>(List.of(course1, course2, course3, course4, course5));
        courseRepository.saveAll(courses);
    }

    @Test
    public void deleteCourseWithoutDeletingItsStudents() {

        var numberOfCourses = courseService.getAllCourses().size();
        var numberOfEnrolledStudents = studentService.getAllStudents().size();
        var courseToBeDeleted = courseService.getCourseById(1L);

        courseService.deleteCourseById(courseToBeDeleted.getId());

        assertEquals(numberOfCourses - 1, courseService.getAllCourses().size());
        assertEquals(numberOfEnrolledStudents, studentService.getAllStudents().size());
    }




}