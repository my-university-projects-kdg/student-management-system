package be.kdg.programming5.service;

import be.kdg.programming5.domain.Course;
import be.kdg.programming5.domain.CourseRequest;
import be.kdg.programming5.repository.CourseRequestRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class CourseRequestServiceImpl implements CourseRequestService {
    private final CourseRequestRepository courseRequestRepository;

    public CourseRequestServiceImpl(CourseRequestRepository courseRequestRepository) {
        this.courseRequestRepository = courseRequestRepository;
    }

    @Override
    public CourseRequest saveRequest(String message, Long studentId, Long courseId) {
        var courseRequest = new CourseRequest(message, studentId, courseId);
        courseRequestRepository.save(courseRequest);
        return courseRequest;
    }

    @Override
    public List<CourseRequest> getAllUnApprovedRequests() {
        return courseRequestRepository.findCourseRequestsByApproved(false);
    }

    @Override
    @Transactional
    public void updateStatus(Long studentId, Long courseId, boolean approved) {
        courseRequestRepository.updateStatus(studentId, courseId, approved);
    }

    @Override
    public List<CourseRequest> getUnApprovedDisEnrollmentRequestsByStudentId(Long studentId) {
        return courseRequestRepository.findCourseRequestsByStudentIdAndApproved(studentId, false);
    }

    @Override
    @Transactional
    public void cancelDisEnrolmentRequestsByStudentIdAndCourseId(Long studentId, Long courseId) {
        courseRequestRepository.deleteRequestByStudentIdAndCourseId(studentId, courseId);
    }

}
