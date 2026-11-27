package com.example.springserver.Server;

import com.example.springserver.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Studentserver {


    List<Student> studentList = new ArrayList<>();

    public  String addStudent(Student student){
        studentList.add(student);
        return "success";
    }

    public List<Student> display(){
        return studentList;
    }

    public Student getStudentById(int id){
        for(Student s : studentList){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }

    public Student getStudentByName(String name){
        for(Student n : studentList){
            if(name.equals(n.getName())){
                return n;
            }
        }
        return null;
    }

    public String updatestudent(Student student){
        for(int i=0;i<studentList.size();i++){
            if(studentList.get(i).getId() == student.getId()){
                studentList.set(i,student);
                return "changed";
            }
        }
        return "not found";
    }

    public String deleteById(int id){
        for(int i=1;i<studentList.size();i++){
            if(studentList.get(i).getId() == id){
                studentList.remove(id);
                return "deleted Successfully";
            }
        }
        return "Not found";
    }
}
