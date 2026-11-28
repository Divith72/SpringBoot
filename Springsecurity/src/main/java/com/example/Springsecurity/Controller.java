package com.example.Springsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @Autowired
    StudentService studentService;

    @GetMapping("/home")
    public String getHome(HttpServletRequest request) {
        return "id->" + request.getSession().getId();
    }

    @GetMapping("/csrftoken")
    public CsrfToken gettoken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }


    @GetMapping("/about")
    public String getAbout(){
        return "About";
    }

    @PostMapping("/addstudent")
    public String addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }
}
