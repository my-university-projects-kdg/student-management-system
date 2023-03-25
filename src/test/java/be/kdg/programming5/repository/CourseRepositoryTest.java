package be.kdg.programming5.repository;


import static org.junit.jupiter.api.Assertions.assertEquals;

import be.kdg.programming5.domain.Course;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Profile("repository-test")
class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;
    Course course1;
    Course course2;

    @BeforeAll
    void setup() {
        course1 = new Course("Programming 5", "This is a description");
        course2 = new Course("Data 5", "This is a description");
        List<Course> courses = new ArrayList<>(List.of(course1, course2));
        courseRepository.saveAll(courses);
    }

    @Test
    void findCourseByName() {
        var result1 = courseRepository.findCourseByNameOrDescription("Programming 5");
        result1.forEach(res -> {
            assertEquals(res.getName(), "Programming 5");
            assertEquals(res.getDescription(), "This is a description");
        });

    }
}