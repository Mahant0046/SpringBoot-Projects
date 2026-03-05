package com.example.Spring_Sec_Demo.Controller;

import com.example.Spring_Sec_Demo.Model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    public List<Student> students=new ArrayList<>(List.of(
            new Student(10,"Mahantesh","Java"),
            new Student(11,"Amol","Javascript")
    ));

    @GetMapping("/Students")
    public List<Student> getStudents(){
        return students;
    }

    @PostMapping("/addStudents")
    public void addStudents(@RequestBody Student student){
        students.add(student);
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
