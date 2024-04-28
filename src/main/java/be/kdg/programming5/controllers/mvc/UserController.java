package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.api.dtos.StudentDto;
import be.kdg.programming5.controllers.mvc.viewmodels.RegistrationViewModel;
import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.service.StudentService;
import be.kdg.programming5.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Slf4j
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

    @GetMapping("/getPassage")
    public ModelAndView getPassage() {
        return new ModelAndView("bible_quotes");
    }

    @GetMapping("/notifications")
    public ModelAndView showNotification() {
        var mav = new ModelAndView();
        mav.setViewName("course_requests");
        return mav;
    }

    @GetMapping("/register")
    public ModelAndView registerNewUser() {
        var mav = new ModelAndView();
        mav.setViewName("register");
        mav.addObject("gender_values", Gender.values());
        mav.addObject("students", new RegistrationViewModel());

        return mav;
    }


    @PostMapping("/register")
    public String processNewUser(@Valid @ModelAttribute("students")
                                 RegistrationViewModel registrationViewModel
            ,
                                 BindingResult errors, Model model, HttpServletRequest request) throws ServletException {
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> log.error(error.toString()));
            model.addAttribute("gender_values", Gender.values());
            return "register";
        } else if (!(userService.existsUser(registrationViewModel.getUsername()))) {
            var newUser = userService.createNewUser(registrationViewModel.getUsername(), registrationViewModel.getPassword());
            var newStudent = new StudentDto(registrationViewModel.getFirstName(), registrationViewModel.getLastName(),
                    registrationViewModel.getGender(),
                    registrationViewModel.getDob(),
                    registrationViewModel.getEmail());

            studentService.register(newUser.getId(), newStudent.getFirstName(), newStudent.getLastName(), newStudent.getGender(),
                    newStudent.getBirthdate(), newStudent.getEmail());

            request.login(registrationViewModel.getUsername(), registrationViewModel.getPassword());
            return "redirect:/";
        }
        return "register";
    }

}
