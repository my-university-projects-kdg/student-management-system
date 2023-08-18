package be.kdg.programming5.controllers.api;

import be.kdg.programming5.service.notification.NotificationService;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/api/notifications/{userId}")
    public List<?> getNotificationsForUser(@PathVariable Long userId) {
        return notificationService.getUserNotifications(userId);
    }

}
