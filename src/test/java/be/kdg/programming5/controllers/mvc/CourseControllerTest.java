//package be.kdg.programming5.controllers.mvc;
//
//import be.kdg.programming5.service.CourseService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Profile;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
//
//@AutoConfigureMockMvc
//@SpringBootTest
//class CourseControllerTest {
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Test
//    void showCoursesPage() throws Exception {
//        mockMvc.perform(get("/courses"))
//                .andExpect(view().name("courses"));
//    }
//}