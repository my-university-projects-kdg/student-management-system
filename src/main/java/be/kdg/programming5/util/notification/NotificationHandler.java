package be.kdg.programming5.util.notification;


import be.kdg.programming5.domain.User;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationHandler {
    SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/application")
    @SendTo("/all/message")
    public CourseRequest sendToAllUsers(final CourseRequest courseRequest) {
        return courseRequest;
    }

    @MessageMapping("/private")
    public CourseRequest sendToSpecificUser(@Payload CourseRequest courseRequest, User user) {
        simpMessagingTemplate.convertAndSendToUser(user.getUsername(), "/specific", courseRequest);
        return courseRequest;
    }
}
