package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.NewUserViewModel;
import be.kdg.programming5.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Controller
public class RegistrationController {
    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("register")
    public String registerNewUser(@Valid NewUserViewModel userViewModel, HttpServletRequest request) throws ServletException {
        userService.createNewUser(userViewModel.getUsername(), userViewModel.getPassword());
        request.login(userViewModel.getUsername(), userViewModel.getPassword());
        return "redirect:/home";
    }
}