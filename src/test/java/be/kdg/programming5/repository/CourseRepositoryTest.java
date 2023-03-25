package be.kdg.programming5.repository;


import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import be.kdg.programming5.domain.Course;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseRepositoryTest {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private MockMvc mockMvc;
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

//    @AfterAll
    @Test
    void deleteCourseById() {
        try {
            mockMvc.perform(delete("/api/courses/{courseId}", course1.getId()))
                    .andExpect(status().isNoContent());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}