package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.CourseViewModel;
import be.kdg.programming5.domain.Course;
import be.kdg.programming5.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;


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

    public CourseController(CourseService courseService, ModelMapper modelMapper) {
        this.courseService = courseService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/courses")
    public ModelAndView showCoursesPage(@RequestParam(defaultValue = "0") int pageNumber) {

        var mav = new ModelAndView();
        mav.setViewName("courses");
        Page<Course> page = courseService.getCoursesPage(pageNumber);
        mav.addObject("all_courses", page);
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

    @GetMapping("/courses/add")
    public ModelAndView addStation() {
        var mav = new ModelAndView();
        mav.setViewName("add_course");
        return mav;
    }


}
