//package be.kdg.programming5.config;
//
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//
//import javax.sql.DataSource;
//
//@Configuration
//public class H2SQLDatabaseConfig {
//    @Bean
//    public DataSource dataSource() {
//        return DataSourceBuilder
//                .create()
//                .driverClassName("org.h2.Driver")
//                .url("jdbc:h2:file:./db/studentsdb")
//                .username("")
//                .password("")
//                .build();
//
//    }
//}
