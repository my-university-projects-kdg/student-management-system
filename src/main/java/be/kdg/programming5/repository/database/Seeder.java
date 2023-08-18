package be.kdg.programming5.repository.database;

import be.kdg.programming5.domain.User;
import be.kdg.programming5.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static be.kdg.programming5.config.security.permission.ApplicationUserRole.ADMIN;
import static be.kdg.programming5.config.security.permission.ApplicationUserRole.ADMIN_TRAINEE;

@Component
@Slf4j
public class Seeder implements CommandLineRunner {
    private final PasswordEncoder encoder;
    private final UserRepository userRepository;

    @Autowired
    public Seeder(PasswordEncoder encoder, UserRepository userRepository) {
        this.encoder = encoder;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        List<User> admins = new ArrayList<>(List.of(
                new User("admin", "admin", ADMIN),
                new User("nojar", "nojar", ADMIN_TRAINEE)
        ));
        admins.forEach(admin -> userRepository.findByUsername(admin.getUsername())
                .ifPresentOrElse(
                        user -> {
                            log.debug("Username {} already exists", admin.getUsername());
                        }, () -> {
                            admin.setPassword(encoder.encode(admin.getPassword()));
                            userRepository.save(admin);
                        }
                )
        );

    }
}
