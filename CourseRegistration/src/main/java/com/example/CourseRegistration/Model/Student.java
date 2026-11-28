package com.example.CourseRegistration.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    String email;
    String coursename;

    public Student() {
    }

    public Student(int id, String name, String email, String coursename) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.coursename = coursename;
    }
}
