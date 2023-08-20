package be.kdg.programming5.service;

import be.kdg.programming5.domain.User;
import be.kdg.programming5.config.security.permission.ApplicationUserRole;

import java.util.List;
import java.util.Optional;

public interface UserService {

    Optional<User> getUserByUsername(String username);

    User getUserByUsernameAndPassword(String username, String password);

    Boolean existsUser(String username);

    User createNewUser(String username, String password);

    User getUserByStudentId(Long studentId);

    List<User> getUserByRole(ApplicationUserRole role);
    User getUserById(Long userId);
}
