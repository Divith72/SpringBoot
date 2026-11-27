package com.example.springbootserver.Controller;

import com.example.springbootserver.Service.Studentservice;
import com.example.springbootserver.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Studentcontroller {

    @Autowired
    Studentservice studentservice;

    @GetMapping("/student")
    public List<Student> getStudent(){
        return studentservice.getStudent();
    }

    @GetMapping("/student/{id}")
    public  Student getStudentById(@PathVariable int id){
        return studentservice.getStudentById(id);
    }

    @GetMapping("/student/dept/{department}")
    public List<Student> getStudentByDepartment(@PathVariable String department){
        return studentservice.findByDepartment(department);
    }

    @GetMapping("/Student")
    public List<Student> getStudentByNameAndDepartment(
        @Param("name") String name,
        @Param("department") String department
    ){
        return studentservice.findByNameAndDepartment(name,department);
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
