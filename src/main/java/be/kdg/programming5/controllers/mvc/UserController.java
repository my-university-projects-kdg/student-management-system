package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.NewUserViewModel;
import be.kdg.programming5.service.StudentService;
import be.kdg.programming5.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Controller
public class UserController {
    private final UserService userService;
    private final StudentService studentService;

    public UserController(UserService userService, StudentService studentService) {
        this.userService = userService;
        this.studentService = studentService;
    }
    @GetMapping("/login")
    public ModelAndView showLogin() {
        var mav = new ModelAndView();
        mav.setViewName("login");
        return mav;
    }
    @GetMapping("/register")
    public ModelAndView registerNewUser() {
        var mav = new ModelAndView();
        mav.setViewName("register");
        return mav;
    }

    @PostMapping("/register")
    public String registerNewUser(@Valid NewUserViewModel userViewModel, HttpServletRequest request) throws ServletException {
        userService.createNewUser(userViewModel.getUsername(), userViewModel.getPassword());
        request.login(userViewModel.getUsername(), userViewModel.getPassword());
        return "redirect:/home";
    }
}