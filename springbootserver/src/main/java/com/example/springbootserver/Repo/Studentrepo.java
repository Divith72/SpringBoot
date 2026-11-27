package com.example.springbootserver.Repo;

import com.example.springbootserver.Model.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface Studentrepo extends JpaRepository<Student,Integer> {

    //declaration query
    List<Student> findByDepartment(String department);
    List<Student> findByEmail(String email);

    //NativeQuery
    @Query(value ="select * from student where name=:name and department",nativeQuery = true)
    List<Student> findByNameAndDepartment(@RequestParam("name") String name,
                                          @RequestParam("department") String department
    );

}
