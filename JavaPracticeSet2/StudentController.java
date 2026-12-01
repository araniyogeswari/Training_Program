
package com.example.welcomeapi;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student ID: 101, Name: Arani Yogeswari, Department: Artificial Intelligence and Data Science, Course: B.Tech";
    }

    @GetMapping("/student/name")
    public String studentName() {
        return "Arani Yogeswari";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Artificial Intelligence and Data Science";
    }
}
