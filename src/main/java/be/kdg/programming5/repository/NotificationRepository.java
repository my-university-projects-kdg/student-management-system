package be.kdg.programming5.repository;

import be.kdg.programming5.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    @Query("SELECT n FROM  notifications n WHERE n.receiver =:userId")
    List<Notification> findNotificationsForUserByReceiver(Long userId);
}
