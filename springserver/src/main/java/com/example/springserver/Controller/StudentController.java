package com.example.springserver.Controller;

import com.example.springserver.Server.Studentserver;
import com.example.springserver.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController

public class StudentController {

//    @GetMapping("/")
//    public String d(){
//        return "run Successfully";
//    }
//
//    @GetMapping("/home")
//    public String display() {
//        return "Hello World";
//    }
//
//    @GetMapping("/about")
//    public String show(){
//        return "about the application";
//    }

    @Autowired
    Studentserver studentserver;

    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentserver.display();
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id){
        return studentserver.getStudentById(id);
    }

    @GetMapping("/student/name/{name}")
    public Student getStudentByName(@PathVariable String name){
        return studentserver.getStudentByName(name);
    }

    @PostMapping("/create")
    public String create(@RequestBody Student student){
        return studentserver.addStudent(student);
    }

    @PutMapping("/student")
    public String update(@RequestBody Student student){
        return studentserver.updatestudent(student);
    }

    @DeleteMapping("/student/{id}")
    public String delete(@PathVariable int id){
        return studentserver.deleteById(id);
    }
}
