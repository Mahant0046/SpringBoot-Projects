package com.example.SpringJpaDemo.Controller;

import com.example.SpringJpaDemo.Entities.EmployeeEntity;
import com.example.SpringJpaDemo.Repositories.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HomeController {

        @Autowired
        public EmployeeRepo employeeRepo;

        @GetMapping("/{Id}")
        public EmployeeEntity getEmployee(@PathVariable long Id){
            return employeeRepo.findById(Id).orElse(null);
        }

        @GetMapping("")
        public List<EmployeeEntity> getEmployee(){
            return employeeRepo.findAll();
        }

        @PostMapping("/addEmployee")
        public EmployeeEntity addEmployees(@RequestBody EmployeeEntity emp){
            employeeRepo.save(emp);
            return emp;
        }
}
