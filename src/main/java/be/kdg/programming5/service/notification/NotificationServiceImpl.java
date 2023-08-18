package be.kdg.programming5.service.notification;

import be.kdg.programming5.controllers.api.dtos.NotificationDto;
import be.kdg.programming5.domain.Notification;
import be.kdg.programming5.repository.NotificationRepository;
import be.kdg.programming5.service.UserService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.user.SimpUserRegistry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final SimpUserRegistry userRegistry;

    public NotificationServiceImpl(NotificationRepository notificationRepository, SimpMessagingTemplate messagingTemplate, SimpUserRegistry userRegistry) {
        this.notificationRepository = notificationRepository;
        this.messagingTemplate = messagingTemplate;
        this.userRegistry = userRegistry;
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
            if (userRegistry.getUser(notification.to().toString()) != null) {
                messagingTemplate.convertAndSendToUser(notification.to().toString(), "/notification", notification);
            } else {
                saveNotification(notification.to(), senderId, notification.message());
            }
        }
    }
}
