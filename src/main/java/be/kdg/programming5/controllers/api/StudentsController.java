package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.*;
import be.kdg.programming5.security.permission.AdminOnly;
import be.kdg.programming5.security.permission.StudentOnly;
import be.kdg.programming5.service.StudentService;
import be.kdg.programming5.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/students")
public class StudentsController {
    private final StudentService studentService;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Autowired
    public StudentsController(StudentService studentService, UserService userService, ModelMapper modelMapper) {
        this.studentService = studentService;
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("{studentId}")
    @AdminOnly
    public ResponseEntity<StudentDto> retrieveStudentByID(@PathVariable Long studentId) {
        var student = studentService.getStudentById(studentId);
        if (student != null) {
            return new ResponseEntity<>(modelMapper.map(student, StudentDto.class), HttpStatus.OK);
        } else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    @AdminOnly
    public ResponseEntity<NewStudentDto> addNewStudent(@RequestBody @Valid NewStudentDto student) {
        if (!(userService.existsUser(student.getUsername()))) {
            var newUser = userService.createNewUser(student.getUsername(), studentService.getDefaultPassword());
            var newStudent = new StudentDto(student.getFirstName(), student.getLastName(), student.getGender(), student.getBirthdate(), student.getEmail());
            studentService.register(newUser.getId(), newStudent.getFirstName(), newStudent.getLastName(), newStudent.getGender(), newStudent.getBirthdate(), newStudent.getEmail());
            var createdStudent = studentService.getStudentIdByUserId(newUser.getId());
            log.info(String.format("newStudentId : %d", createdStudent.getId()));
            student.setId(createdStudent.getId());
        }

        return new ResponseEntity<>(modelMapper.map(student, NewStudentDto.class), HttpStatus.CREATED);
    }

    @DeleteMapping(path = "{studentId}")
    @AdminOnly
    public ResponseEntity<Void> deleteStudent(@PathVariable("studentId") Long studentId) {
        System.out.println(studentId);
        var student = studentService.getStudentById(studentId);
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            studentService.removeStudent(studentId);
            log.info(String.format("Course Id %d deleted", studentId));

            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PutMapping(path = "{studentId}")
    @AdminOnly
    public ResponseEntity<StudentDto> updateStudent(@PathVariable("studentId") Long studentId, @RequestBody StudentDto studentDto) {
        var student = studentService.getStudentById(studentId);
        if (student == null) {
            return new ResponseEntity<>(modelMapper.map(studentDto, StudentDto.class), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.FOUND);
        }
    }


    @GetMapping("search")
    @AdminOnly
    public ResponseEntity<List<StudentDto>> searchStudents(@RequestParam String searchValue) {
        var students = studentService.searchStudents(searchValue);

        if (students.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(students.stream().map(student -> new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getGender(), student.getBirthdate(), student.getEmail())).toList(), HttpStatus.OK);
        }
    }

    @GetMapping("{studentId}/enrolled-courses")
    @AdminOnly
    public ResponseEntity<List<StudentCoursesDto>> getEnrolledCourses(@PathVariable Long studentId) {
        var student = studentService.getStudentWithGroupAndCourses(studentId);
        var enrolledCourses = student.getCourses();
        return new ResponseEntity<>(enrolledCourses.stream().map(course -> modelMapper.map(course, StudentCoursesDto.class)).collect(Collectors.toSet()).stream().toList(), HttpStatus.OK);
    }

    @GetMapping("{studentId}/group")
    @AdminOnly
    public ResponseEntity<StudentGroupDto> retrieveStudentGroup(@PathVariable Long studentId) {
        var student = studentService.getStudentWithGroupAndCourses(studentId);
        var group = new StudentGroupDto(student.getGroup().getId(), student.getGroup().getName(), student.getGroup().getSeats());
        return new ResponseEntity<>(modelMapper.map(group, StudentGroupDto.class), HttpStatus.OK);
    }

    @GetMapping("{studentId}/profile")
    @StudentOnly
    public ResponseEntity<StudentDto> editStudentProfile(@PathVariable Long studentId) {

        studentService.updateStudent();
    }

}