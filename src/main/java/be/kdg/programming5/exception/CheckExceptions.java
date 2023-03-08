package be.kdg.programming5.exception;

import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import org.springframework.stereotype.Component;

@Component
public interface CheckExceptions {
    static void checkIfGroupIsNull(Student student) throws  IllegalStateException{

        if (student.getGroup() == null)
            student.setGroup(Group.defaultGroup());
    }
}
