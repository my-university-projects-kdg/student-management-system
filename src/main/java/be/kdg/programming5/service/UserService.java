package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.Optional;

public interface UserService {

    Optional<User> getUserByUsername(String username);

    User getUserByUsernameAndPassword(String username, String password);

    Boolean existsUser(String username);

    User createNewUser(String username, String password);

}
