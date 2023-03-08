package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.NewStudentDto;
import be.kdg.programming5.controllers.api.dtos.StudentDto;
import be.kdg.programming5.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/management/api/students")
public class StudentManagementController {
    private final StudentService studentService;

    public StudentManagementController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping
    @PreAuthorize("hasAuthority('student:write')")
    public ResponseEntity<NewStudentDto> registerNewStudent(@RequestBody StudentDto student) {
        studentService.addStudent(student.getFirstName(), student.getLastName(), student.getGender(),
                student.getBirthdate(), student.getEmail());
        return new ResponseEntity<>(new NewStudentDto(student.getFirstName(), student.getLastName(), student.getGender(),
                student.getBirthdate(), student.getEmail()), HttpStatus.CREATED);
    }

    @DeleteMapping(path = "{studentId}")
    @PreAuthorize("hasAuthority('student:write')")
    public ResponseEntity<Void> deleteStudent(@PathVariable("studentId") Long studentId) {
        var student = studentService.getStudentById(studentId);
        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            studentService.removeStudent(student.getId());
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PutMapping(path = "{studentId}")
    @PreAuthorize("hasAuthority('student:write')")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable("studentId") Long studentId, @RequestBody StudentDto studentDto) {
        var student = studentService.getStudentById(studentId);
        if (student == null) {
            return new ResponseEntity<>(
                    new StudentDto(studentDto.getId(), studentDto.getFirstName(), studentDto.getLastName(), studentDto.getGender()
                            , studentDto.getBirthdate(), studentDto.getEmail(), studentDto.getGroup(), studentDto.getCourses()), HttpStatus.OK);

        } else {

            return new ResponseEntity<>(HttpStatus.FOUND);
        }
    }
}
