package com.example.Spring_Sec_Demo.Controller;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpRequest;

@RestController
public class HelloController {

    @GetMapping("/")
    public String Greet(){
        return  "Hello World!";
    }

    @GetMapping("/about")
    public String about(HttpServletRequest request){
        return "Hello"+ " " +request.getSession().getId();
    }
}
