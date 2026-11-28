package com.example.CourseRegistration.Service;

import com.example.CourseRegistration.Model.Student;
import com.example.CourseRegistration.Repo.Studentrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    Studentrepo studentrepo;

    public List<Student> getStudent() {
        return studentrepo.findAll();
    }

    public String addStudent(Student student) {
        studentrepo.save(student);
        return "Added Successfully";
    }
    public String update(Student student) {

        if (studentrepo.existsById(student.getId())) {
            studentrepo.save(student);
            return "Updated Successfully";
        }
        return "Not Found";
    }

    public String deleteStudent(int id) {

        if (studentrepo.existsById(id)) {
            studentrepo.deleteById(id);
            return "Deleted Successfully";
        }
        return "Not Found";
    }

}
