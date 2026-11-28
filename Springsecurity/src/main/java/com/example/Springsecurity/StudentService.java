package com.example.Springsecurity;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    List<Student> studentList = new ArrayList<>();

    public String addStudent(Student student) {
        studentList.add(student);
        return "Successfully";
    }
}
