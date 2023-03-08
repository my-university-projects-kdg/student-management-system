package be.kdg.programming5.controllers.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {


    @GetMapping("/login")
    public ModelAndView showLogin() {
        var mav = new ModelAndView();
        mav.setViewName("login");
        return mav;
    }

//    @GetMapping("register")
//    public ModelAndView registerNewUser() {
//        var mav = new ModelAndView();
//        mav.setViewName("signup");
//        return mav;
//    }
//    @PostMapping("register")
//    public String registerNewUser(@Valid NewUserViewModel userViewModel,
//            HttpServletRequest request) throws ServletException {
//        userService.createNewUser(
//                userViewModel.getUsername(),
//                userViewModel.getPassword1());
//        request.login(
//                userViewModel.getUsername(),
//                userViewModel.getPassword1());
//        return "redirect:/home";
//    }

}
