package be.kdg.programming5.repository;

import be.kdg.programming5.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User> findByUsername(String username);

    User findAppUserByUsernameIgnoreCaseAndPassword(String username, String password);

    Boolean existsAppUserByUsername(String username);
}
