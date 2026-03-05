package com.example.Spring_Sec_Demo.Service;


import com.example.Spring_Sec_Demo.Dao.UserRepo;
import com.example.Spring_Sec_Demo.Model.Users;
import com.example.Spring_Sec_Demo.Model.userPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class userDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users=userRepo.findByName(username);
        if (users==null)
        {
            System.out.println("User Not Found");
            throw  new UsernameNotFoundException("User Not Found");
        }
        return new userPrinciple(users);
    }
}
