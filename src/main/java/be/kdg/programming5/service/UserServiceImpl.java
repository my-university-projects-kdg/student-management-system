package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.User;
import be.kdg.programming5.repository.UserRepository;
import be.kdg.programming5.security.ApplicationUserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static be.kdg.programming5.security.ApplicationUserRole.STUDENT;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User getUserByUsernameAndPassword(String username, String password) {
        return userRepository.findAppUserByUsernameIgnoreCaseAndPassword(username, password);
    }

    @Override
    public Boolean existsUser(String username) {
        return userRepository.existsAppUserByUsername(username);
    }

    @Override
    public User createNewUser(String username, String password) {
        User user = new User(username, passwordEncoder.encode(password) ,STUDENT);
        return userRepository.save(user);

    }

}