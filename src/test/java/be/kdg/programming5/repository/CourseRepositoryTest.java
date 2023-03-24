package be.kdg.programming5.repository;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import be.kdg.programming5.domain.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

@SpringBootTest
class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findCourseByName() {
        var course = new Course("Test Course", "This is a test course.");

        courseRepository.save(course);
        var result = courseRepository.findCourseByName("Test Course");
        assertEquals(course, result);
    }
}