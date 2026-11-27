package com.example.springserver;

import jdk.jfr.DataAmount;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Student {

    int id;
    String name;
    String department;

    public Student(String department, String name, int id) {
        this.department = department;
        this.name = name;
        this.id = id;
    }

    public Student(){
    }
}
