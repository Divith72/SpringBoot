package com.example.springbootserver.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {
    @Id
    int id;
    String name;
    String email;
    String department;

    public Student(String name, int id, String email, String department) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.department = department;
    }

    public Student() {
    }
}
