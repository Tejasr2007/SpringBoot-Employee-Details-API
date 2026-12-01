package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {

    @GetMapping("/student")
    public String college(){
        return "studentId=101,name=teju,department=cse";
    }
    @GetMapping ("/student/name")
    public String department(){
        return "teju";
    }
    @GetMapping("/student/department")
    public String course(){
        return "computer science and enginerring";
    }

}
