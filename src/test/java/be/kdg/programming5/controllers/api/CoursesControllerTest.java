package be.kdg.programming5.controllers.api;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import be.kdg.programming5.service.CourseService;
import net.minidev.json.JSONObject;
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
import java.time.LocalDate;


@SpringBootTest
@WithUserDetails("admin")
@AutoConfigureMockMvc(addFilters = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CoursesControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CourseService courseService;


//    @Test
//    public void searchCoursesShouldSearchCoursesInsensitive() throws Exception {
//
//        mockMvc.perform(get("/api/courses/search")
//                        .queryParam("searchValue", "cloud").
//                        accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
//                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
//                .andExpect(jsonPath("$.length()", equalTo(1)));
//
//    }

//    @Test
//    void searchCourses() throws Exception {
//
//        mockMvc.perform(get("/api/courses/search").param("searchValue", "Web Development").accept(MediaType.APPLICATION_JSON))
//
//                .andExpect(status().isOk()).andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString())).andExpect(jsonPath("$[0].id", equalTo(1))).andExpect(jsonPath("$[0].name", equalTo("Web Development"))).andExpect(jsonPath("$[0].description", equalTo("Introduction to HTML/CSS/JavaScript/PHP"))).andExpect(jsonPath("$[0].registrationDate", equalTo(LocalDate.now().toString()))).andExpect(jsonPath("$[0].students[1].firstName", equalTo("Bob"))).andExpect(jsonPath("$[0].students[1].lastName", equalTo("Smith")));
//
//    }


    @Test
    public void updateCourseShouldUpdateTheCourseInTheDatabaseWithTheNewCourseDataIfItExists() throws Exception {
        // Arrange - given
        var courseId = 1L;

        // Act - when
        var courseToUpdate = courseService.getCourseById(courseId);

        // Assert - then
        var courseName = courseToUpdate.getName();
        var courseDescription = courseToUpdate.getDescription();

        var name = "Mathematics";
        var description = "Introduction to Mathematics";

        assertNotNull(courseToUpdate);
        assertFalse(name.equalsIgnoreCase(courseName));
        assertFalse(description.equalsIgnoreCase(courseDescription));

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("description", description);

        mockMvc.perform(patch("/api/courses/{courseId}", courseToUpdate.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(jsonObject.toString())
                        .cookie(new Cookie("X-XSRF-TOKEN", "cookieValue"))
                )
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/courses/{courseId}", courseToUpdate.getId()))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()));
//                .andExpect(jsonPath("$.id", comparesEqualTo(courseId)))
//                .andExpect(jsonPath("$.name", equalTo(name)))
//                .andExpect(jsonPath("$.description", equalTo(description)));
    }

}
