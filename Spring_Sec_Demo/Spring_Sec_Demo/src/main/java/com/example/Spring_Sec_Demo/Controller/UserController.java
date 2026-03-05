package com.example.Spring_Sec_Demo.Controller;

import com.example.Spring_Sec_Demo.Model.Users;
import com.example.Spring_Sec_Demo.Service.JwtServices;
import com.example.Spring_Sec_Demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtServices jwtServices;

    @PostMapping("Register")
    public Users register(@RequestBody Users user){
        return userService.saveUser(user);
    }

    @GetMapping("allUsers")
    public List<Users> getUsers(){
        return userService.getAllusers();
    }

    @PostMapping("Login")
    public String login(@RequestBody Users user){

        Authentication authentication=authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getName(),user.getPassword()));

        if(authentication.isAuthenticated())
            return  jwtServices.generateToken(user.getName());
        else
            return  "Failed to authenticate";

    }
}
