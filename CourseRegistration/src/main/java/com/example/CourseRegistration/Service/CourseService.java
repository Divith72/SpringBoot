package com.example.CourseRegistration.Service;

import com.example.CourseRegistration.Model.Course;
import com.example.CourseRegistration.Repo.Courserepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    Courserepo courserepo;

    public List<Course> getCourse() {
        return courserepo.findAll();
    }

    public Course addCourse(Course course) {
        return courserepo.save(course);
    }

    public String updateCourse(Course course) {
        if (courserepo.existsById(course.getId())) {
            courserepo.save(course);
            return "Updated Successfully";
        }
        return "Not Found";
    }

    public String deleteCourseById(String id) {
        if (courserepo.existsById(id)) {
            courserepo.deleteById(id);
            return "Deleted Successfully";
        }
        return "Not Found";
    }
}
