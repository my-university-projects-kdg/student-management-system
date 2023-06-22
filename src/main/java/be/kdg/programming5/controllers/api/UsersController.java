package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.RegisterDto;
import be.kdg.programming5.domain.User;
import be.kdg.programming5.service.UserService;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class UsersController {
    private final UserService userService;
    private final Faker faker;

    @Autowired
    public UsersController(UserService userService) {
        this.userService = userService;
        faker = new Faker();
    }

    @PostMapping("register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody RegisterDto registrationDto) {
        userService.createNewUser(registrationDto.getFirstName() + registrationDto.getLastName(), registrationDto.getPassword());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping(value = "jokes/random", produces = MediaType.TEXT_PLAIN_VALUE)
    @ResponseBody
    public String getRandomJoke() {
        return faker.chuckNorris().fact();
    }
}
