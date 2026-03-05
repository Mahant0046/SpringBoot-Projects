package com.Mahant.SpringBootRest.Service;

import java.util.ArrayList;
import java.util.List;

import com.Mahant.SpringBootRest.Model.JobPost;
import com.Mahant.SpringBootRest.Repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class JobService {


    @Autowired
    public JobRepo repo;


    List<JobPost> jobs=new ArrayList<>();

    //method to return all JobPosts
    public List<JobPost> getAllJobs() {
//        return repo.getAllJobs();    // Using Rest Without database
          return repo.findAll();
    }

    // method to add a jobPost
    public void addJobPost(JobPost jobPost) {
//        repo.addJobPost(jobPost);  // Using Rest
          repo.save(jobPost);
    }

    public JobPost getJob(int postId) {
//       return repo.getJob(postId);
         return repo.findById(postId).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
//        return repo.updatePost(jobPost);
          repo.save(jobPost);
    }

    public String deleteJob(int postId) {
//        return repo.removeJobPost(postId);
        repo.deleteById(postId);
        return "Success";
    }

    public void load() {

        // Java Developer Job Post
        jobs.add(new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")));

        // Frontend Developer Job Post
        jobs.add(
                new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
                        3, List.of("HTML", "CSS", "JavaScript", "React")));

        // Data Scientist Job Post
        jobs.add(new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                List.of("Python", "Machine Learning", "Data Analysis")));

        // Network Engineer Job Post
        jobs.add(new JobPost(4, "Network Engineer",
                "Design and implement computer networks for efficient data communication", 5,
                List.of("Networking", "Cisco", "Routing", "Switching")));

        // Mobile App Developer Job Post
        jobs
                .add(new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android",
                        3, List.of("iOS Development", "Android Development", "Mobile App")));

        repo.saveAll(jobs);

    }


    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}