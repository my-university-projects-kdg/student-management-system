package be.kdg.programming5.domain.bible;

import javax.persistence.*;

import java.util.List;

@Entity(name = "BOOKS")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Chapter> chapters;
}
