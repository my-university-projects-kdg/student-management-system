package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.CourseViewModel;
import be.kdg.programming5.domain.Course;
import be.kdg.programming5.security.permission.AdminOnly;
import be.kdg.programming5.security.permission.AdminTrainer;
import be.kdg.programming5.service.CourseCsvService;
import be.kdg.programming5.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;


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
    private final CourseCsvService courseCsvService;

    private final ModelMapper modelMapper;

    public CourseController(CourseService courseService, CourseCsvService courseCsvService, ModelMapper modelMapper) {
        this.courseService = courseService;
        this.courseCsvService = courseCsvService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/courses")
    @PreAuthorize("hasAnyRole('ADMIN_TRAINEE','ADMIN')")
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
    @AdminOnly
    public ModelAndView addCourse() {
        var mav = new ModelAndView();
        mav.setViewName("add_course");
        return mav;
    }

    @GetMapping("/courses-csv")
    @AdminOnly
    public ModelAndView uploadCsv() {
        var mav = new ModelAndView("courses_csv");
        mav.getModel().put("inProgress", false);
        return mav;
    }

    @PostMapping("/courses-csv")
    @AdminOnly
    public ModelAndView uploadCsv(@RequestParam("courses_csv") MultipartFile file) throws IOException {

        courseCsvService.processCsv(file.getInputStream());
        var mav = new ModelAndView("courses_csv");
        mav.getModel().put("inProgress", true);
        return mav;
    }
}
