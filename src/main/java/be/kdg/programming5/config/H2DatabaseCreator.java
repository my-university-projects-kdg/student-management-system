package be.kdg.programming5.config;

import org.springframework.stereotype.Component;

@Component
//@Profile("dev")

public class H2DatabaseCreator {
//    private final JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    public H2DatabaseCreator(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }

//    @PostConstruct
//    public void loadData() {
//        jdbcTemplate.update("DROP TABLE IF EXISTS STUDENTS");
//        jdbcTemplate.update("CREATE TABLE STUDENTS(ID SERIAL PRIMARY KEY, " + "FIRSTNAME VARCHAR(100) NOT NULL, " +
//                "LASTNAME VARCHAR(100)NOT NULL ,EMAIL VARCHAR(100),BIRTHDATE DATE,GRADE NUMERIC)");
//        jdbcTemplate.update("INSERT INTO STUDENTS(FIRSTNAME, LASTNAME) VALUES ('JONES', 'JACK'), ('POTTER', 'JACK'),('POTTER', 'MIA'),('REED', 'JACK')");
//
//    }
}
