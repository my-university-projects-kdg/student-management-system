//package be.kdg.programming5.controllers.api;
//
//import static org.hamcrest.Matchers.equalTo;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//import be.kdg.programming5.service.CourseService;
//import net.minidev.json.JSONObject;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestInstance;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.time.LocalDate;
//
//
//@SpringBootTest
//@WithUserDetails("admin")
//@AutoConfigureMockMvc(addFilters = false)
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//class CoursesControllerTest {
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired
//    private CourseService courseService;
//
//
//    @Test
//    public void searchCoursesShouldSearchCoursesInsensitive() throws Exception {
//
//        mockMvc.perform(get("/api/courses/search")
//                        .queryParam("searchValue", "cloud")
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
//                .andExpect(jsonPath("$.length()", equalTo(1)));
//
//    }
//
//    @Test
//    void searchCourses() throws Exception {
//
//        mockMvc.perform(get("/api/courses/search")
//                        .param("searchValue", "Web Development")
//                        .accept(MediaType.APPLICATION_JSON))
//
//                .andExpect(status().isOk())
//                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
//                .andExpect(jsonPath("$[0].id", equalTo(1)))
//                .andExpect(jsonPath("$[0].name", equalTo("Web Development")))
//                .andExpect(jsonPath("$[0].description", equalTo("Introduction to HTML/CSS/JavaScript/PHP")))
//                .andExpect(jsonPath("$[0].registrationDate", equalTo(LocalDate.now().toString())))
//                .andExpect(jsonPath("$[0].students[1].firstName", equalTo("Bob")))
//                .andExpect(jsonPath("$[0].students[1].lastName", equalTo("Smith")));
//
//    }
//
//
//    @Test
//    public void updateCourse() throws Exception {
//        var course = courseService.getCourseById(1L);
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("name", "Mathematics");
//        jsonObject.put("description",  "Introduction to Mathematics");
//
//        mockMvc.perform(patch("/api/courses/{courseId}", course.getId())
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(jsonObject.toString()))
//                .andExpect(status().isOk());
//
//        mockMvc.perform(get("/api/courses/{courseId}", course.getId()))
//                .andExpect(status().isOk())
//                .andExpect(header().string(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON.toString()))
//                .andExpect(jsonPath("$.id", equalTo(1)))
//                .andExpect(jsonPath("$.name", equalTo("Mathematics")))
//                .andExpect(jsonPath("$.description", equalTo("Introduction to Mathematics")));
//    }
//
//}
