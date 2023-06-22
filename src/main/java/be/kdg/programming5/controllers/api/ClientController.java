package be.kdg.programming5.controllers.api;

import be.kdg.programming5.controllers.api.dtos.NewCourseDto;
import be.kdg.programming5.service.CourseService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/courses")
public class ClientController {
    private final CourseService courseService;
    private final ModelMapper modelMapper;

    public ClientController(CourseService courseService, ModelMapper modelMapper) {
        this.courseService = courseService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("add")
    public ResponseEntity<NewCourseDto> addCourse(@RequestBody @Valid NewCourseDto newCourse) {
        courseService.addCourse(newCourse.getName(), newCourse.getDescription());
        return new ResponseEntity<>(modelMapper.map(newCourse, NewCourseDto.class), HttpStatus.CREATED);
    }


}
