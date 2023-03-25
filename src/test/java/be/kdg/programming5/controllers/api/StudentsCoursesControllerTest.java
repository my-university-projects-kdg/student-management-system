package be.kdg.programming5.controllers.api;

import be.kdg.programming5.service.CourseService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@AutoConfigureMockMvc(addFilters = false)
@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Profile("controller-test")

class StudentsCoursesControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CourseService courseService;


    @Test
    void removeStudentFromCourse() throws Exception {
        var numberOfForCourseOne = courseService.getCourseById(1L).getStudents().size();

        // Arrange

        mockMvc.perform(delete("/api/courses/{courseId}/students/{studentId}", 1L, 1L))
                .andExpect(status().isNoContent())
                .andExpect((ResultMatcher) jsonPath("$.students.size", Matchers.equalTo(numberOfForCourseOne - 1)))
                .andReturn();

    }

    @Test
    void deleteCourseById() {
        try {
            mockMvc.perform(delete("/api/courses/{courseId}", 1L))
                    .andExpect(status().isNoContent());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
