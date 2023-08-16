package be.kdg.programming5.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity(name = "CourseRequest")
@NoArgsConstructor
@Getter
@Setter
public class CourseRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String message;
    private Long studentId;
    private Long courseId;
    private boolean isApproved;

    public CourseRequest(String message, Long studentId, Long courseId) {
        this.message = message;
        this.studentId = studentId;
        this.courseId = courseId;
        this.isApproved = false;

    }

    public CourseRequest(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.isApproved = false;
    }
}
