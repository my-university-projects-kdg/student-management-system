package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.CourseDto;
import be.kdg.programming5.controllers.api.dtos.CourseStudentDto;
import be.kdg.programming5.controllers.api.dtos.GroupDto;
import be.kdg.programming5.controllers.api.dtos.NewGroupDto;
import be.kdg.programming5.security.AdminOnly;
import be.kdg.programming5.service.GroupService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * This is a REST API controller for managing students and their groups.
 * The controller is responsible for handling HTTP requests and responses for CRUD (Create, Read, Update, Delete) operations on students and groups.
 */
@Slf4j
@RestController
@RequestMapping("/api/groups")
public class GroupsController {
    /**
     * The group service that provides access to group data.
     */
    private final GroupService groupService;
    /**
     * The model mapper for mapping objects to DTOs.
     */
    private final ModelMapper modelMapper;

    @Autowired
    public GroupsController(GroupService groupService, ModelMapper modelMapper) {
        this.groupService = groupService;
        this.modelMapper = modelMapper;
    }


    @AdminOnly
    @PostMapping()
    public ResponseEntity<NewGroupDto> createNewCourse(@RequestBody @Valid NewGroupDto newGroupDto) {
        groupService.addGroup(newGroupDto.getName(), newGroupDto.getSeats());
        return new ResponseEntity<>(modelMapper.map(newGroupDto, NewGroupDto.class), HttpStatus.CREATED);
    }


    /**
     * Deletes a group by its ID.
     *
     * @param groupId The ID of the group to delete.
     * @return A response entity with a NO_CONTENT status code if the group was deleted,or a NOT_FOUND status code if no group was found.
     */
    @AdminOnly
    @DeleteMapping("{groupId}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long groupId) {
        var group = groupService.getGroupById(groupId);
        if (group == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            groupService.deleteGroupById(groupId);
            log.info(String.format("Group Id %d deleted", groupId));
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("search")
    public ResponseEntity<List<GroupDto>> searchGroup(@RequestParam String searchValue) {
        var groups = groupService.searchCourse(searchValue);
        if (groups.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            System.out.println(groups);
            return new ResponseEntity<>(groups.stream().map(group -> new GroupDto(group.getId(),
                            group.getName(), group.getSeats()))
                    .collect(Collectors.toSet()).stream().toList(),
                    HttpStatus.OK);
        }
    }


//    /**
//     * Endpoint to update an existing course.
//     *
//     * @param courseId      ID of the course to update.
//     * @param updatedCourse DTO object representing the updated course.
//     * @return ResponseEntity with the updated CourseDto object and an HTTP status code.
//     */
//    @AdminOnly
//    @PatchMapping("{courseId}")
//    public ResponseEntity<CourseDto> updateCourse(@PathVariable Long courseId, @RequestBody @Valid CourseDto updatedCourse) {
//        var existingCourse = courseService.getCourseById(courseId);
//        if (existingCourse == null) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        } else {
//            existingCourse.setName(updatedCourse.getName());
//            existingCourse.setDescription(updatedCourse.getDescription());
//            courseService.updateCourse(existingCourse.getId(), existingCourse.getName(), existingCourse.getDescription());
//            log.info(String.format("Course %s has been updated", updatedCourse));
//            return new ResponseEntity<>(modelMapper.map(updatedCourse, CourseDto.class), HttpStatus.OK);
//        }
//    }

//    @GetMapping("page")
//    public Page<Course> getCourses(@RequestParam Integer page, @RequestParam Integer size,
//                                   @RequestParam String sortingField, @RequestParam String sortingDirection) {
//        log.info("handling users request: {}, {}, {}, {}", page, size, sortingField, sortingDirection);
//        return courseService.fetchCourses(page, size, sortingField, sortingDirection);
//    }
}
