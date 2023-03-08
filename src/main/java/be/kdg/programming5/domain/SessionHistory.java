package be.kdg.programming5.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
public class SessionHistory {
    private String url;
    private LocalDateTime dateTime;

    public SessionHistory(String url) {
        this.url = url;
        this.dateTime= LocalDateTime.now();
    }
}
