package com.example.springbootserver.Service;

import com.example.springbootserver.Repo.Studentrepo;
import com.example.springbootserver.Model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Studentservice {
    @Autowired
    Studentrepo studentrepo;


    public List<Student> getStudent() {
        return studentrepo.findAll();
    }

    public Student getStudentById(int id) {
        return studentrepo.findById(id).orElse(new Student());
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

    public List<Student> findByDepartment(String department){
        return studentrepo.findByDepartment(department);
    }

    public List<Student> findByNameAndDepartment(String name, String department) {
        return studentrepo.findByNameAndDepartment(name,department);
    }
}
