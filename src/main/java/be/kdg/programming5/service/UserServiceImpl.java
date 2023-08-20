package be.kdg.programming5.service;

import be.kdg.programming5.domain.User;
import be.kdg.programming5.repository.UserRepository;
import be.kdg.programming5.config.security.permission.ApplicationUserRole;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static be.kdg.programming5.config.security.permission.ApplicationUserRole.STUDENT;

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
        User user = new User(username, passwordEncoder.encode(password), STUDENT);
        return userRepository.save(user);

    }

    @Override
    public User getUserByStudentId(Long studentId) {
        return userRepository.findUserByStudentId(studentId);
    }

    @Override
    public List<User> getUserByRole(ApplicationUserRole role) {
        return userRepository.getUserByRoleEquals(role);
    }

    @Override
    public User getUserById(Long userId) {
        return userRepository.findUserById(userId);
    }

}
