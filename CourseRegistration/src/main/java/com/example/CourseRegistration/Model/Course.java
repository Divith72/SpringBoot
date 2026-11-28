package com.example.CourseRegistration.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {

    @Id
    String Id;
    String coursename;
    int time;

    public Course() {
    }

    public Course(String Id, String coursename, int time) {
        this.Id = Id;
        this.coursename = coursename;
        this.time = time;
    }
}
