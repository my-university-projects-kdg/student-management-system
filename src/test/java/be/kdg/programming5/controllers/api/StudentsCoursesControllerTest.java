//package be.kdg.programming5.controllers.api;
//
//import be.kdg.programming5.service.CourseService;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestInstance;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.hamcrest.Matchers.equalTo;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//
//@AutoConfigureMockMvc(addFilters = false)
//@SpringBootTest
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//@WithUserDetails("admin")
//class StudentsCoursesControllerTest {
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired
//    private CourseService courseService;
//    int numberOfForCourseOne;
//
//    @BeforeAll
//    void setup() {
//        numberOfForCourseOne = courseService.getCourseById(1L).getStudents().size();
//
//    }
//
//    @Test
//    void removeStudentFromCourse() throws Exception {
//
//        mockMvc.perform(delete("/api/courses/{courseId}/students/{studentId}", 1L, 1L))
//                .andExpect(status().isNoContent())
//                .andReturn();
//
//        mockMvc.perform(get("/api/courses/{courseId}", 1L)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.students.size()", equalTo(numberOfForCourseOne - 1)));
//    }
//
//    @Test
//    void deleteCourseById() {
//        try {
//            mockMvc.perform(delete("/api/courses/{courseId}", 1L))
//                    .andExpect(status().isNoContent());
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
