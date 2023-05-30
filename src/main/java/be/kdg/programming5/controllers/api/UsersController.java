package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.RegisterDto;
import be.kdg.programming5.domain.User;
import be.kdg.programming5.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class UsersController {
    private final UserService userService;

    @Autowired
    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody RegisterDto registrationDto) {
        userService.createNewUser(registrationDto.getFirstName() + registrationDto.getLastName(), registrationDto.getPassword());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
