package be.kdg.programming5.controllers.mvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@SpringBootTest
class CourseControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void showCoursesPage_AdminRole() throws Exception {
        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(view().name("courses"));
    }

    @Test
    @WithMockUser(username = "trainee", roles = {"ADMIN_TRAINEE"})
    void showCoursesPage_AdminTraineeRole() throws Exception {
        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(view().name("courses"));
    }

    @Test
    @WithMockUser(username = "user")
    void showCoursesPage_UserRole() throws Exception {
        mockMvc.perform(get("/courses"))
                .andExpect(status().isForbidden());
    }
}
