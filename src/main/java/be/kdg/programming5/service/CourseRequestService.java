package be.kdg.programming5.service;

import be.kdg.programming5.domain.CourseRequest;

import java.util.List;


public interface CourseRequestService {
    CourseRequest saveRequest(String message, Long studentId, Long courseId);


    List<CourseRequest> getAllUnApprovedRequests();


    void updateStatus(Long studentId, Long courseId, boolean approved);


    List<CourseRequest> getUnApprovedRequestsByStudentId(Long studentId);

    void cancelRequestsByStudentIdAndCourseId(Long studentId, Long courseId);
}
