package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.CourseViewModel;
import be.kdg.programming5.controllers.mvc.viewmodels.StudentViewModel;
import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.SessionHistoryService;
import be.kdg.programming5.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;


/**
 * Created by
 *
 * @author RANSFORD ADDAI
 * on 18/10/2022 16:23
 */
@Controller
@Slf4j
public class CourseController {
    private final CourseService courseService;
    private final ModelMapper modelMapper;
    private final SessionHistoryService sessionHistoryService;


    public CourseController(CourseService courseService, ModelMapper modelMapper, SessionHistoryService sessionHistoryService) {
        this.courseService = courseService;
        this.modelMapper = modelMapper;
        this.sessionHistoryService = sessionHistoryService;
    }

    @GetMapping("/courses")
//    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public ModelAndView allCourses() {
        var mav = new ModelAndView();
        mav.setViewName("courses");
        mav.addObject("all_courses",
                courseService.getAllCourses()
                        .stream()
                        .map(course -> new CourseViewModel(course.getId(), course.getName(), course.getDescription())).toList());
        return mav;
    }

    @GetMapping("/course")
    public ModelAndView oneCourse(@RequestParam("courseId") long courseId) {
        var course = courseService.getCourseById(courseId);
        var mav = new ModelAndView();
        mav.setViewName("courses");
        modelMapper.map(course, CourseViewModel.class);
        mav.addObject("one_course", modelMapper.map(course, CourseViewModel.class));
        return mav;
    }

    @GetMapping("/add_course")
    public ModelAndView addStation() {
        var mav = new ModelAndView();
        mav.setViewName("add_course");
        return mav;
    }



}
