package be.kdg.programming5.domain.bible;

import javax.persistence.*;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity(name = "BIBLE")
@NoArgsConstructor
public class Bible {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String version;

    @OneToMany( cascade = CascadeType.ALL)
    private List<Book> books;

    // Constructors, getters, and setters
}
