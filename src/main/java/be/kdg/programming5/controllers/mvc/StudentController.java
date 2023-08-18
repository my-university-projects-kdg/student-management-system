package be.kdg.programming5.controllers.mvc;


import be.kdg.programming5.config.security.permission.AdminOnly;
import be.kdg.programming5.config.security.permission.StudentOnly;
import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.StudentService;
import be.kdg.programming5.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.ModelAndView;

import java.security.Principal;


/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 14 14/10/2022
 */
@Controller
@SessionScope
@Slf4j
@RequestMapping("/students")
public class StudentController {

    private static final int LIMIT = 10;
    private final StudentService studentService;
    private final GroupService groupService;
    private final CourseService courseService;
    private final UserService userService;

    @Autowired
    public StudentController(StudentService studentService, GroupService groupService, CourseService courseService, UserService userService) {
        this.studentService = studentService;
        this.groupService = groupService;
        this.courseService = courseService;
        this.userService = userService;
    }


    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN_TRAINEE','ADMIN')")
    public ModelAndView showStudentsPage(@RequestParam(defaultValue = "0") int pageNumber) {

        var mav = new ModelAndView();
        mav.setViewName("students");
        var page = studentService.getStudentsPage(pageNumber, LIMIT);
        mav.addObject("students", page);
        return mav;
    }

    @GetMapping(value = "add")
    @AdminOnly
    public ModelAndView addStudent() {
        var mav = new ModelAndView();
        mav.setViewName("add_student");
        return mav;
    }

    @GetMapping(value = "profile")
    @StudentOnly
    public ModelAndView showStudentProfile(Principal principal) {
        var mav = new ModelAndView();
        mav.setViewName("student_profile");
        var currentUser = userService.getUserByUsername(principal.getName());
        if (currentUser.isPresent()) {
            mav.addObject("userId", currentUser.get().getId());
            mav.addObject("student", studentService.getStudentByUsername(currentUser.get().getUsername()));
        }

        return mav;
    }

    @GetMapping("{studentId}")
    @AdminOnly
    public ModelAndView showAddStudentsToCoursesPages(@PathVariable Long studentId) {
        var mav = new ModelAndView();
        mav.setViewName("student_group_course");
        mav.addObject("student", studentService.getStudentWithGroupAndCourses(studentId));
        mav.addObject("groups", groupService.getAllGroup());
        mav.addObject("courses", courseService.getAllCourses());
        return mav;
    }

    @GetMapping("course-requests")
    @AdminOnly
    public ModelAndView showCourseRequestPage() {
        var mav = new ModelAndView();
        mav.setViewName("course_requests");
        return mav;
    }
}

