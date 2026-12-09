package com.example.project1_8081;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
})
public class BackendController {

    @GetMapping("/details")
    public String getDetails(){
        return "Hello from port-8081";
    }
}
