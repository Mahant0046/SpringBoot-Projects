package com.Mahant.SpringDataJpaEx.Repo;

import com.Mahant.SpringDataJpaEx.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

//    @Query("select s from Student s where s.name=?1")  //Even we remove this line it will works because int jpa used DSL(Domain Specific Language)
//    behind the scene it creates by mapping the property name and  column name
    List<Student>  findByName(String name);

    List<Student> findByMarksGreaterThan(int marks);
}
