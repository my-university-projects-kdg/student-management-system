package be.kdg.programming5.service.notification;

import be.kdg.programming5.controllers.api.dtos.NotificationDto;
import be.kdg.programming5.domain.Notification;
import be.kdg.programming5.repository.NotificationRepository;
import be.kdg.programming5.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.user.SimpUserRegistry;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final SimpUserRegistry userRegistry;
    private final UserService userService;

    public NotificationServiceImpl(NotificationRepository notificationRepository, SimpMessagingTemplate messagingTemplate, SimpUserRegistry userRegistry, UserService userService) {
        this.notificationRepository = notificationRepository;
        this.messagingTemplate = messagingTemplate;
        this.userRegistry = userRegistry;
        this.userService = userService;
    }

    @Override
    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findNotificationsForUserByReceiver(userId);
    }

    @Override
    public Notification saveNotification(Long to, Long from, String message) {
        var notification = new Notification(to, from, message);
        return notificationRepository.save(notification);
    }

    @Override
    public void sendNotification(NotificationDto notification, Long senderId) {
        if (!(senderId == null)) {
            var user = userRegistry.getUser(userService.getUserByStudentId(notification.to()).getUsername());
            if (user != null) {
                messagingTemplate.convertAndSendToUser(notification.to().toString(), "/notification", notification);
            } else {
                saveNotification(notification.to(), senderId, notification.message());
            }
        }
    }
}
