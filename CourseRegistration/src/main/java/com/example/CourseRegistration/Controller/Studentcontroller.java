package com.example.CourseRegistration.Controller;

import com.example.CourseRegistration.Model.Student;
import com.example.CourseRegistration.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Studentcontroller {

    @Autowired
    StudentService studentservice;

    @GetMapping("/student")
    public List<Student> getStudent(){
        return studentservice.getStudent();
    }

    @PostMapping("/student")
    public String addStudent(@RequestBody Student student){
        return studentservice.addStudent(student);
    }

    @PutMapping("/student")
    public String update(@RequestBody Student student) {
        return studentservice.update(student);
    }

    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentservice.deleteStudent(id);
    }
}
