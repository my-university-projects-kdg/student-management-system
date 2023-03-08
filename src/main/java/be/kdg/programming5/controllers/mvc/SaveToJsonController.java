package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Controller
@Slf4j
public class SaveToJsonController {
    private final JsonWriterServiceImpl jsonWriterService;
    private final StudentService studentService;
    private final SessionHistoryService sessionHistoryService;

    private final CourseService courseService;

    @Autowired
    public SaveToJsonController(JsonWriterServiceImpl jsonWriterService, StudentService studentService, SessionHistoryService sessionHistoryService, CourseService courseService) {
        this.jsonWriterService = jsonWriterService;
        this.studentService = studentService;
        this.sessionHistoryService = sessionHistoryService;
        this.courseService = courseService;
    }
    @RequestMapping(value = "/save/to_json", method = RequestMethod.GET)
    public String saveCourses(@RequestParam(value = "action") String action, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());

//        model.addAttribute("student", studentService.getStudentById(studentId));
//        model.addAttribute("students", studentService.getAllStudents());
//        model.addAttribute("courses", courseService.getAllCourses());
//        model.addAttribute("student_courses", studentService.getStudentById(studentId).getCourses());

        if (action.equalsIgnoreCase("saveStudents")) {
            jsonWriterService.writeStudents(studentService.getAllStudents());
            System.out.println((studentService.getAllStudents()));
            log.info("saving is all students");
        } else if (action.equalsIgnoreCase("saveCourses")) {
            jsonWriterService.writeCourses(courseService.getAllCourses());
            System.out.println(courseService.getAllCourses());

            log.info("saving is all courses");
        }
        return "redirect:/students";
    }
}
