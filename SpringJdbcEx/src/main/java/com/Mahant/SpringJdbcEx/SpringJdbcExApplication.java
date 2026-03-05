package com.Mahant.SpringJdbcEx;

import com.Mahant.SpringJdbcEx.Model.Student;
import com.Mahant.SpringJdbcEx.Service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcExApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcExApplication.class, args);


		Student s=context.getBean(Student.class);
		s.setName("Ramesh");
		s.setRollno(55);
		s.setMarks(90);

		StudentService service=context.getBean(StudentService.class);
		service.addStudent(s);

		List<Student> students=service.getAllStudents();
		for (Student stud:students){
			System.out.println(stud);
		}

	}

}
