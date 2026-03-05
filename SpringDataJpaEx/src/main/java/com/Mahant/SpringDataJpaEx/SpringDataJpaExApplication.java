package com.Mahant.SpringDataJpaEx;

import com.Mahant.SpringDataJpaEx.Model.Student;
import com.Mahant.SpringDataJpaEx.Repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringDataJpaExApplication.class, args);
		StudentRepo repo=context.getBean(StudentRepo.class);

		Student s1=context.getBean(Student.class);
		s1.setName("Ramesh");
		s1.setRollno(20);
		s1.setMarks(90);

		Student s2=context.getBean(Student.class);
		s2.setName("Amol");
		s2.setRollno(53);
		s2.setMarks(90);

		Student s3=context.getBean(Student.class);
		s3.setName("Mahantesh");
		s3.setRollno(54);
		s3.setMarks(80);


		// Inserting object into database
		repo.save(s2);

		// save method can be used to update the record
//		repo.save(s3);

		// selecting the records
//		List<Student> studs=repo.findAll();
//		System.out.println(studs);

		// selecting only one record
//		Optional<Student> s=repo.findById(54);   // it returns optional to prevent from null pointer exception
//		System.out.println(s.orElse(new Student())); //returns the object otherwise empty student object

		//Removing record
//		repo.delete(s2);
//		repo.deleteById(53);

		// find by name
//		System.out.println(repo.findByName("Amol"));

		// find by marks >70
		System.out.println(repo.findByMarksGreaterThan(70));
	}

}
