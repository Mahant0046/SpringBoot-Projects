package com.example.Spring_Sec_Demo.Dao;

import com.example.Spring_Sec_Demo.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {

    public Users findByName(String username);
}
