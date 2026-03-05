package com.example.SpringOauthDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("Hello")
    public String greet(){
        return  "Welcome TO OAuth2";
    }

}
