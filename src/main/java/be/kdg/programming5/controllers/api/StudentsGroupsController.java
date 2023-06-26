package be.kdg.programming5.controllers.api;

import be.kdg.programming5.config.security.permission.AdminOnly;
import be.kdg.programming5.service.StudentGroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentsGroupsController {
    private final StudentGroupService studentGroupService;


    public StudentsGroupsController(StudentGroupService studentGroupService) {
        this.studentGroupService = studentGroupService;
    }

    /**
     * Endpoint to remove a student from a group.
     *
     * @param studentId ID of the student to remove from a group.
     * @param groupId   ID of the group from which to remove the student.
     * @return ResponseEntity with an HTTP status code.
     */
    @AdminOnly
    @DeleteMapping("groups/{groupId}/students/{studentId}")
    public ResponseEntity<Void> removeStudentFromGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        if (studentGroupService.existsStudentAndGroup(studentId, groupId)) {
            studentGroupService.removeStudentFromGroup(groupId, studentId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Endpoint to add a student from a group.
     *
     * @param studentId ID of the student to add to a group.
     * @param groupId   ID of the group to add a student to.
     * @return ResponseEntity with an HTTP status code.
     */
    @AdminOnly
    @PostMapping("students/{studentId}/groups/{groupId}")
    public ResponseEntity<Void> addStudentToGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        if (studentGroupService.existsStudentAndGroup(studentId, groupId)) {
            studentGroupService.addStudentToGroup(studentId, groupId);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}