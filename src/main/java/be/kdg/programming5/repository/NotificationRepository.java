package be.kdg.programming5.repository;

import be.kdg.programming5.util.notification.CourseRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends JpaRepository<CourseRequest, Long> {
}
