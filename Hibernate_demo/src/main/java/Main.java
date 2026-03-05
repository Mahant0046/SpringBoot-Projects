import Entities.Developer;
import Entities.Laptop;
import Entities.Student;
import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- STEP 1: SECURE CONFIGURATION ---

        // Load the .env file from the project root
        Dotenv dotenv = Dotenv.load();

        // Initialize the Hibernate Configuration object
        Configuration cfg = new Configuration().configure();

        // Inject sensitive credentials from .env into the configuration
        // This overrides any hardcoded values in hibernate.cfg.xml
        cfg.setProperty("hibernate.connection.url", dotenv.get("DB_URL"));
        cfg.setProperty("hibernate.connection.username", dotenv.get("DB_USER"));
        cfg.setProperty("hibernate.connection.password", dotenv.get("DB_PASSWORD"));

        // Register the Entity classes to the configuration
        cfg.addAnnotatedClass(Student.class)
                .addAnnotatedClass(Laptop.class)
                .addAnnotatedClass(Developer.class);

        // --- STEP 2: SESSION MANAGEMENT ---

        // Using try-with-resources to ensure SessionFactory and Session close automatically
        try (SessionFactory sf = cfg.buildSessionFactory();
             Session session = sf.openSession()) {

            // --- PART 1: BASIC CRUD (STUDENT ENTITY) ---

            Transaction t1 = session.beginTransaction();

            Student s1 = new Student();
            s1.setId(101);
            s1.setName("Mahantesh");
            s1.setAge(23);

            // Save the student object
            session.persist(s1);
            t1.commit();
            System.out.println("Student saved successfully!");

            // Read Operation: Retrieve student by Primary Key (ID)
            Student retrievedStudent = session.find(Student.class, 101);
            System.out.println("Retrieved Student: " + retrievedStudent);

            // Fetching all records using HQL (Hibernate Query Language)
            List<Student> students = session.createSelectionQuery("from Student", Student.class)
                    .getResultList();

            System.out.println("--- Current Student List ---");
            students.forEach(System.out::println);


            // --- PART 2: RELATIONSHIPS (DEVELOPER & LAPTOP) ---

            Transaction t2 = session.beginTransaction();

            // 1. Create Laptop objects
            Laptop lap1=new Laptop();
            lap1.setLid(321);
            lap1.setLname("Dell");
            lap1.setRam("16gb");

            Laptop lap2=new Laptop();
            lap2.setLid(123);
            lap2.setLname("Lenovo");
            lap2.setRam("8gb");

            Laptop lap3=new Laptop();
            lap3.setLid(143);
            lap3.setLname("Apple");
            lap3.setRam("16gb");


            // 2. Create Developer objects
            Developer d1=new Developer();
            d1.setId(102);
            d1.setName("Mahantesh");
            d1.setTech("Java");

            Developer d2=new Developer();
            d2.setId(101);
            d2.setName("Ramesh");
            d2.setTech("Python");

            Developer d3=new Developer();
            d3.setId(103);
            d3.setName("Amol");
            d3.setTech("Javascript");
            // 3. Establish Bidirectional Relationship
            // Setting Laptops for Developers
            d1.setLaptops(Arrays.asList(lap1));
            d2.setLaptops(Arrays.asList(lap2));
            d3.setLaptops(Arrays.asList(lap2, lap3));

            // Setting Developers for Laptops (Required for Many-to-Many)
            lap1.setDevelopers(Arrays.asList(d1));
            lap2.setDevelopers(Arrays.asList(d2, d3));
            lap3.setDevelopers(Arrays.asList(d1, d3));

            // 4. Persist all entities
            // If "cascade" is not set in Entities, we must persist each individually
            session.persist(lap1);
            session.persist(lap2);
            session.persist(lap3);

            session.persist(d1);
            session.persist(d2);
            session.persist(d3);

            // Optional: Use merge if the state of d1 was modified after being detached
            session.merge(d1);

            t2.commit();
            System.out.println("Relationships established and saved!");

        } catch (Exception e) {
            System.err.println("Hibernate Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
