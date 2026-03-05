package com.example.Spring_Sec_Demo.Service;

import com.example.Spring_Sec_Demo.Dao.UserRepo;
import com.example.Spring_Sec_Demo.Model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;


    private BCryptPasswordEncoder encoder =new BCryptPasswordEncoder(12);


    public Users saveUser(Users user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return user;
    }

    public List<Users> getAllusers() {
        return userRepo.findAll();
    }
}
