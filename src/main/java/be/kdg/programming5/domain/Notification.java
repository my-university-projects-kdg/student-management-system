package be.kdg.programming5.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@Entity(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long receiver;
    private Long sender;
    private String message;
    private boolean isRead;
    private LocalDateTime timeSent;

    public Notification(Long receiver, Long sender, String message) {
        this.receiver = receiver;
        this.sender = sender;
        this.message = message;
        this.isRead = false;
        this.timeSent = LocalDateTime.now();
    }
}
