package be.kdg.programming5.repository;

import be.kdg.programming5.domain.CourseRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRequestRepository extends JpaRepository<CourseRequest, Long> {
    @Query(value = "SELECT r FROM CourseRequest r WHERE  r.isApproved =:approved")
    List<CourseRequest> findCourseRequestsByApproved(boolean approved);

    @Modifying
    @Query(value = "UPDATE CourseRequest r SET r.isApproved =:approved WHERE r.studentId =:studentId AND r.courseId=:courseId")
    void updateStatus(Long studentId, Long courseId, boolean approved);

    @Query(value = "SELECT r FROM CourseRequest r  WHERE r.isApproved =:approved AND r.studentId =:studentId")
    List<CourseRequest> findCourseRequestsByStudentIdAndApproved(Long studentId, boolean approved);

    @Modifying
    @Query(value = "DELETE FROM CourseRequest r WHERE r.studentId=:studentId AND r.courseId=:courseId AND r.isApproved =false AND r.message ='disenroll'")
    void deleteDisEnrollmentRequest(Long studentId, Long courseId);
}
