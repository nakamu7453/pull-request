package raizetech.student.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import raizetech.student.management.data.Student;
import raizetech.student.management.data.StudentsCourses;
import raizetech.student.management.service.StudentService;

import java.util.List;


@RestController
public class StudentController {


    private final StudentService service;

    public  StudentController(StudentService service){
        this.service = service;
    }

    @GetMapping("/studentList")
    public List<Student> getStudentList() {
        // 30代の人のみ返す
        return service.searchStudentList();
    }


    @GetMapping("/studentsCourseList")
    public List<StudentsCourses> getStudentsCourseList(){
        // Javaコースのみ返す
        return service.searchStudentsCourseList();

        }



}




