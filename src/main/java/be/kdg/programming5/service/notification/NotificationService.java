package be.kdg.programming5.service.notification;

import be.kdg.programming5.controllers.api.dtos.NotificationDto;
import be.kdg.programming5.domain.Notification;

import java.security.Principal;
import java.util.List;

public interface NotificationService {
    List<Notification> getUserNotifications(Long userId);

    Notification saveNotification(Long to, Long from, String message);

    void sendNotification(NotificationDto notification, Long senderId);
}
