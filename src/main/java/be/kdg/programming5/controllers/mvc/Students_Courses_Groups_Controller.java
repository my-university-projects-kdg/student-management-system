//package be.kdg.programming5.controllers.mvc;
//
//import be.kdg.programming5.repository.CourseStudentRepository;
//import be.kdg.programming5.service.*;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.ModelAndView;
//
//@Slf4j
//@Controller
//public class Students_Courses_Groups_Controller {
//    private final StudentService studentService;
//    private final StudentCourseService studentCourseService;
//    private final CourseService courseService;
//    private final SessionHistoryService sessionHistoryService;
//    private final StudentGroupService studentGroupService;
//    private final CourseStudentRepository courseStudentRepository;
//    private final GroupService groupService;
//
//
//    @Autowired
//    public Students_Courses_Groups_Controller(StudentService studentService, StudentCourseService studentCourseService, CourseService courseService, SessionHistoryService sessionHistoryService, StudentGroupService studentGroupService, CourseStudentRepository courseStudentRepository, GroupService groupService) {
//        this.studentService = studentService;
//        this.studentCourseService = studentCourseService;
//        this.courseService = courseService;
//        this.sessionHistoryService = sessionHistoryService;
//        this.studentGroupService = studentGroupService;
//        this.courseStudentRepository = courseStudentRepository;
//        this.groupService = groupService;
//    }
//
//
//}
////
////    @RequestMapping(value = "/students/{studentId}/courses", method = RequestMethod.GET)
////    public String studentsAddCourse(@RequestParam(value = "action") String action, @PathVariable Long studentId, @RequestParam String courseId, Model model, HttpServletRequest request) {
////
////        sessionHistoryService.addSessionToHistory(request.getRequestURI());
////        model.addAttribute("student", studentService.getStudentById(studentId));
////        model.addAttribute("students", studentService.getAllStudents());
////        model.addAttribute("courses", courseService.getAllCourses());
////        model.addAttribute("student_courses", studentService.getStudentById(studentId).getCourses());
////
////        if (studentService.getStudentById(studentId) != null && action.equalsIgnoreCase("save")) {
////            studentCourseService.enrollStudentInCourse(studentId, courseId);
////        } else if (studentService.getStudentById(studentId) != null && action.equalsIgnoreCase("remove")) {
////            courseStudentRepository.removeStudentFromCourse(courseService.getCourseByName(courseId).getId(), studentId);
////        } else if (studentService.getStudentById(studentId) != null && action.equalsIgnoreCase("addGroup")) {
////            studentGroupService.addStudentToGroup(studentId, courseId);
////        } else if ((studentService.getStudentById(studentId) != null && action.equalsIgnoreCase("leaveGroup"))) {
////            studentGroupService.removeStudentFromGroup(studentId);
////        }
////        return "redirect:/students/addcourse/" + studentId;
////    }
////
////    @GetMapping(path = "/courses/course/{id}/students/enrolled")
////    public String showEnrolledStudents(Model model, HttpServletRequest request, @PathVariable Long id) {
////        sessionHistoryService.addSessionToHistory(request.getRequestURI());
////        model.addAttribute("students", studentCourseService.getEnrolledStudentsPerCourse(id));
//////        log.info(studentCourseService.getEnrolledStudentsPerCourse(id).toString());
////        log.info("Controller is running showEnrolledStudents");
////        return "studentsEnrolledToCourse";
////    }
////
////
////    @GetMapping(path = "/api/v1/management/courses/dis-enrolled/student/{id}")
////    public String removeStudentFromCourse(Model model, HttpServletRequest request, @RequestParam Long studentId, @PathVariable Long id) {
////        sessionHistoryService.addSessionToHistory(request.getRequestURI());
////
////        model.addAttribute("students", studentCourseService.getEnrolledStudentsPerCourse(id).remove(
////                studentService.getStudentById(studentId)
////        ));
////        log.info(String.format("deleting %s from course %s", studentId, id));
//////        log.info(studentCourseService.getEnrolledStudentsPerCourse(id).toString());
////        log.info("Controller is running showEnrolledStudents");
////        return "redirect:/courses/course/" + id + "/students/enrolled";
////    }
////    @RequestMapping(value = "/students/addcourse/{id}", method = RequestMethod.GET)
////    public String addCourseToStudent(@PathVariable("id") Long studentId, Model model, HttpServletRequest request) {
////        sessionHistoryService.addSessionToHistory(request.getRequestURI());
////        model.addAttribute("courses", courseService.getAllCourses());
////        model.addAttribute("groups", groupService.getAllGroup());
////        model.addAttribute("student", studentService.getStudentById(studentId));
////        log.info("Controller is running addCourseToStudent");
////        return "add_studentcourse";
////    }
