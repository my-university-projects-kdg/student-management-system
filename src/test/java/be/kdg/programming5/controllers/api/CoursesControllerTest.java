package be.kdg.programming5.controllers.api;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.service.CourseService;
import net.minidev.json.JSONObject;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;

import javax.servlet.http.Cookie;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@WithUserDetails("admin")
@AutoConfigureMockMvc()
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CoursesControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CourseService sut;

    @Autowired
    private CourseRepository courseRepository;

    @BeforeAll
    void setup() {
        courseRepository.save(new Course("French Language", null));
        courseRepository.save(new Course("Catering Service", null));
    }

    @Test
    public void searchCoursesShouldSearchCoursesInsensitive() throws Exception {

        mockMvc.perform(get("/api/courses/search").queryParam("searchValue", "cloud")
                        .accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.length()", equalTo(1)));

    }

    @Test
    public void updateCourseShouldUpdateTheCourseInTheDatabaseWithTheNewCourseDataIfItExists() throws Exception {
        // Arrange - given
        var courseId = 1L;
        var courseToUpdate = sut.getCourseById(courseId);
        var courseNameToUpdate = courseToUpdate.getName();
        var courseDescriptionToUpdate = courseToUpdate.getDescription();

        // Act - when
        var name = "Mathematics";
        var description = "Introduction to Mathematics";

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("description", description);
        mockMvc.perform(patch("/api/courses/{courseId}", courseToUpdate.getId())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonObject.toString()).cookie(new Cookie("X-XSRF-TOKEN", "cookieValue")))
                // Assert - then
                .andExpect(status().isOk());

        // Act - when
        mockMvc.perform(get("/api/courses/{courseId}", courseToUpdate.getId()))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.name", equalTo(name)))
                .andExpect(jsonPath("$.description", equalTo(description)));
        // Assert - then
        assertNotNull(courseToUpdate);
        assertFalse(name.equalsIgnoreCase(courseNameToUpdate));
        assertFalse(description.equalsIgnoreCase(courseDescriptionToUpdate));

    }

    @Test
    public void updateCourseShouldNotUpdateTheCourseIfAnotherCourseWithTheNewCourseNameExists() throws Exception {
        // Arrange - given
        var existingCourseName = "Catering Service";
        var existingCourse = sut.getCourseByName(existingCourseName);

        // Act - when
        var newCourseName = "French Language";
        var newCourseDescription = "Introduction to French Language";

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", newCourseName);
        jsonObject.put("description", newCourseDescription);

        mockMvc.perform(patch("/api/courses/{courseId}", existingCourse.getId())
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonObject.toString())
                        .cookie(new Cookie("X-XSRF-TOKEN", "cookieValue")))
                // Assert - then
                .andExpect(status().isBadRequest());

        // Act - when
        mockMvc.perform(get("/api/courses/{courseId}", existingCourse.getId()))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
                .andExpect(jsonPath("$.name", not(newCourseName)))
                .andExpect(jsonPath("$.name", equalTo(existingCourseName)));
        // Assert - then
        assertNotNull(existingCourse);
        assertEquals(existingCourse.getName(), existingCourseName);
        assertThat(existingCourse.getName()).isNotEqualToIgnoringCase(newCourseName);
    }
}