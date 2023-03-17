package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.StudentViewModel;
import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.service.SessionHistoryService;
import be.kdg.programming5.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 14 14/10/2022
 */
@Controller
@SessionScope
@Slf4j
public class StudentController {

    private static final int LIMIT = 5;
    private final SessionHistoryService sessionHistoryService;
    private final StudentService studentService;
    private String word = "";

    @Autowired
    public StudentController(SessionHistoryService sessionHistoryService, StudentService studentService) {
        this.sessionHistoryService = sessionHistoryService;
        this.studentService = studentService;

    }

    @GetMapping("/students")
    public ModelAndView showCoursesPage(@RequestParam(defaultValue = "0") int pageNumber) {

        var mav = new ModelAndView();
        mav.setViewName("students");
        var page = studentService.getStudentsPage(pageNumber, LIMIT);
        mav.addObject("students", page);
        return mav;
    }

//    @GetMapping("/students")
//    public String viewAllStudents(Model model, HttpServletRequest request) {
//        sessionHistoryService.addSessionToHistory(request.getRequestURI());
//        log.info("controller is running viewAllStudents!");
//        model.addAttribute("students", studentService.getAllStudents());
//        return "students";
//    }


    @GetMapping("/students/addnewstudent")
    public String getAddStudent(Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("gender_values", Gender.values());
        model.addAttribute("students", new StudentViewModel());
        return "add_student";
    }

    //
    @PostMapping(value = "/students/addnewstudent")
    public String processAddStudent(@Valid @ModelAttribute("students")
                                    StudentViewModel studentViewModel,
                                    BindingResult errors, Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> log.error(error.toString()));
            model.addAttribute("gender_values", Gender.values());
            return "add_student";
        } else {
            studentService.addStudent(studentViewModel.getFirstName(), studentViewModel.getLastName(), studentViewModel.getGender(),
                    studentViewModel.getDob(), studentViewModel.getEmail());
            return "redirect:/students";
        }
    }

    @PostMapping("/students/search")
    public String postStudentName(Model model, String name, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        log.info("controller is running postStudentName!");
        word = name;
        model.addAttribute("postStudent", studentService.getStudentByName(word));
        return "searchstudentbyname";
    }

    //
    @GetMapping("/students/search")
    public String searchStudentByName(Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        log.info("controller is running searchStudentByName!");
        postStudentName(model, word, request);
        return "searchstudentbyname";
    }

    @GetMapping("/search/remove/{id}")
    public String deleteFromSearch(@PathVariable(value = "id") long id, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        log.info("controller is running deleteStudentsById!");
        studentService.removeStudent(id);
        return "redirect:/students/search";
    }

    //
    @GetMapping("/api/v1/management/students/remove/{id}")
    public String deleteStudentsById(@PathVariable(value = "id") long id, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        log.info("controller is running deleteStudentsById!");
        studentService.removeStudent(id);
        return "redirect:/students";
    }

    //
    @GetMapping("students/{id}/profile")
    public String showStudentProfile(@PathVariable("id") long id, Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("student", studentService.getStudentById(id));
        log.info("Controller is showing showStudentProfile");
        return "student-profile";
    }

    @GetMapping("students/student/{id}/profile/edit")
    public String editStudentProfile(@PathVariable("id") long id, Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("profile", studentService.getStudentById(id));
        log.info("Controller is showing editStudentProfile");
        return "edit_studentprofile";
    }

    @PostMapping("students/student/{id}/profile")
    public String processEditStudentProfile(Model model, StudentViewModel studentViewModel, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
//        model.addAttribute("save", studentService.updateStudent(studentViewModel.getId(), studentViewModel.getFirstName(),
//                studentViewModel.getLastName(), studentViewModel.getGender(), studentViewModel.getDob(),
//                studentViewModel.getEmail()));
        log.info("Controller is running editProfile");
        return showStudentProfile(studentViewModel.getId(), model, request);
    }


}