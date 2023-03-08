package be.kdg.programming5.service;

import be.kdg.programming5.domain.Gender;
import be.kdg.programming5.domain.Group;
import be.kdg.programming5.domain.Student;
import be.kdg.programming5.exception.StudentNotFoundException;
import be.kdg.programming5.repository.StudentRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Service
@Profile("springdata")
public class StudentServiceImpl implements StudentService {
    StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student getStudentById(Long studentId) {
        Optional<Student> studentOptional = studentRepository.findById(studentId);
        Student student = studentOptional.orElseThrow(() -> new RuntimeException("Student not found"));
        if (student.getGroup() == null) {
            student.setGroup(Group.defaultGroup());
        }
        return student;
    }



@Override
public List<Student> getAllStudents(){
        return(List<Student>)studentRepository.findAll();
        }

@Override
public Student addStudent(String firstName,String lastName,Gender gender,LocalDate dob,String email){
        Student student=new Student(firstName,lastName,gender,dob,email);
        return studentRepository.save(student);
        }


@Override
public void removeStudent(Long studentId){
        studentRepository.deleteById(studentId);
        }


@Override
public void updateStudent(Long id,String firstName,String lastName,Gender gender,LocalDate dob,String email){
        studentRepository.update(id,firstName,lastName,gender,dob,email);
        new Student(firstName,lastName,gender,dob,email);
        }

@Override
public List<Student> getStudentByName(String name){
        String finalName=name.toLowerCase().trim();
        List<Student> studentList=(List<Student>)studentRepository.findAll();
        return studentList.stream().filter(student->student.getFirstName().toLowerCase().contains(finalName)||student.getLastName().toLowerCase().contains(finalName)).toList();
        }

        }
