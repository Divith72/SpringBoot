package com.example.CourseRegistration.Controller;

import com.example.CourseRegistration.Model.Course;
import com.example.CourseRegistration.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Coursecontroller {

    @Autowired
    CourseService courseservice;

    @GetMapping("/course")
    public List<Course> getCourse(){
        return courseservice.getCourse();
    }

    @PostMapping("/course")
    public Course addCourse(@RequestBody Course course){
        return courseservice.addCourse(course);
    }

    @PutMapping("/course")
    public String update(@RequestBody Course course){
        return courseservice.updateCourse(course);
    }

    @DeleteMapping("/course/{id}")
    public String delete(@PathVariable String id){
        return courseservice.deleteCourseById(id);
    }
}
