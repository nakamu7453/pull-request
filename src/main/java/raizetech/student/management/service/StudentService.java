package raizetech.student.management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raizetech.student.management.data.Student;
import raizetech.student.management.data.StudentsCourses;
import raizetech.student.management.repository.StudentRepository;


@Service
public class StudentService {

    private StudentRepository repository;

    @Autowired
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> searchStudentList() {
        return repository.search();
    }

    public List<StudentsCourses> searchStudentsCourseList() {
        return repository.searchStudentsCourses();
    }

//    public List<Student> searchStudentList30() {
//        return repository.search30();
//    }
}


