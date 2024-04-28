package be.kdg.programming5.domain.bible;

import javax.persistence.*;


import java.util.List;


@Entity

public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int number;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Verse> verses;
}
