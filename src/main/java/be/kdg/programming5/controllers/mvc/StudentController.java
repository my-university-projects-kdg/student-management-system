package be.kdg.programming5.controllers.mvc;


import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;
import org.springframework.web.servlet.ModelAndView;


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

    @Autowired
    public StudentController(StudentService studentService, GroupService groupService, CourseService courseService) {
        this.studentService = studentService;
        this.groupService = groupService;
        this.courseService = courseService;
    }


    @GetMapping()
    public ModelAndView showStudentsPage(@RequestParam(defaultValue = "0") int pageNumber) {

        var mav = new ModelAndView();
        mav.setViewName("students");
        var page = studentService.getStudentsPage(pageNumber, LIMIT);
        mav.addObject("students", page);
        return mav;
    }

    @GetMapping(value = "add")
    public ModelAndView addStation() {
        var mav = new ModelAndView();
        mav.setViewName("add_student");
        return mav;
    }

    @GetMapping(value = "profile")
    public ModelAndView showStudentProfile(@RequestParam Long studentId) {
        var mav = new ModelAndView();
        mav.setViewName("student_profile");
        mav.addObject("student", studentService.getStudentById(studentId));
        return mav;
    }

    @GetMapping(value = "blog")
    public ModelAndView showBlog(@RequestParam Long studentId) {
        var mav = new ModelAndView();
        mav.setViewName("blog/index");
        mav.addObject("student", studentService.getStudentById(studentId));
        return mav;
    }

    @GetMapping("{studentId}")
    public ModelAndView showAddStudentsToCoursesPages(@PathVariable Long studentId) {
        var mav = new ModelAndView();
        mav.setViewName("student_group_course");
        mav.addObject("student", studentService.getStudentWithGroupAndCourses(studentId));
        mav.addObject("groups", groupService.getAllGroup());
        mav.addObject("courses", courseService.getAllCourses());
        return mav;
    }
}

