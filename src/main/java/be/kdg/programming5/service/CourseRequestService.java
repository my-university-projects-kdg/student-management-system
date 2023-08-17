package be.kdg.programming5.service;

import be.kdg.programming5.domain.CourseRequest;

import java.util.List;


public interface CourseRequestService {
    CourseRequest saveRequest(String message, Long studentId, Long courseId);


    List<CourseRequest> getAllUnApprovedRequests();


    void updateStatus(Long studentId, Long courseId, boolean approved);


    List<CourseRequest> getUnApprovedDisEnrollmentRequests(Long studentId);

    void cancelDisEnrolmentRequest(Long studentId, Long courseId);
}
