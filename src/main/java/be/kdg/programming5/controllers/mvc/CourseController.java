package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.CourseViewModel;
import be.kdg.programming5.domain.Course;
import be.kdg.programming5.repository.CourseRepository;
import be.kdg.programming5.service.CourseService;
import be.kdg.programming5.service.SessionHistoryService;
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
    private static final int LIMIT = 5;
    private final CourseService courseService;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;
    private final SessionHistoryService sessionHistoryService;


    public CourseController(CourseService courseService, CourseRepository courseRepository, ModelMapper modelMapper, SessionHistoryService sessionHistoryService) {
        this.courseService = courseService;
        this.courseRepository = courseRepository;
        this.modelMapper = modelMapper;
        this.sessionHistoryService = sessionHistoryService;
    }

//    @GetMapping("/courses")
////    @PreAuthorize("hasRole('ROLE_ADMIN')")
//    public ModelAndView allCourses() {
//        var mav = new ModelAndView();
//        mav.setViewName("courses");
//        mav.addObject("all_courses",
//                courseService.getAllCourses()
//                        .stream()
//                        .map(course -> new CourseViewModel(course.getId(), course.getName(), course.getDescription())).toList());
//        return mav;
//    }
//    @GetMapping("/courses")
//    public ModelAndView getCourses(
//                                   @RequestParam(defaultValue = "0") int pageNo,
//                                   @RequestParam(defaultValue = "10") int pageSize,
//                                   @RequestParam(defaultValue = "id") String sortBy) {
//        var mav = new ModelAndView();
//        var page = courseService.getCourses(pageNo, pageSize, sortBy);
//        mav.addObject("all_courses", page.getContent());
//        return mav;
//
////    }
//
//    @GetMapping("/courses")
//    public ModelAndView getCoursesPage(@RequestParam(defaultValue = "0" ) int page ) {
//
//
//        int pageSize = 5; // number of items per page
//        Page<Course> coursesPage = courseService.getAllCoursesPaginated(page, pageSize);
//
//        ModelAndView modelAndView = new ModelAndView("courses");
//        modelAndView.addObject("coursesPage", coursesPage);
//        modelAndView.addObject("currentPage", page);
//        modelAndView.addObject("totalPages", coursesPage.getTotalPages());
//
//        return modelAndView;
//    }
//
//    @GetMapping("/courses")
//    public ModelAndView getAllCoursesPaginated(@RequestParam(defaultValue = "0") int page,
//                                               @RequestParam(defaultValue = "10") int size) {
//        Page<Course> courses = courseRepository.findAll(PageRequest.of(page, size));
//        ModelAndView modelAndView = new ModelAndView("courses");
//        modelAndView.addObject("courses", courses.getContent());
//        modelAndView.addObject("currentPage", courses.getNumber());
//        modelAndView.addObject("totalPages", courses.getTotalPages());
//        return modelAndView;
//    }

    //    @GetMapping("/courses")
//    public String getCoursesPage(@RequestParam(defaultValue = "0") int page,
//                                 @RequestParam(defaultValue = "8") int pageSize,
//                                 @RequestParam(defaultValue = "id") String sortBy,
//                                 Model model) {
//        Page<Course> coursesPage = courseService.getCourses(page, pageSize, sortBy);
//        model.addAttribute("all_courses", coursesPage);
//        return "courses";
//    }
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
//    @PreAuthorize("hasPermission()")
    @PreAuthorize("hasAuthority('course:write')")
    public ModelAndView addStation() {
        var mav = new ModelAndView();
        mav.setViewName("add_course");
        return mav;
    }


}
