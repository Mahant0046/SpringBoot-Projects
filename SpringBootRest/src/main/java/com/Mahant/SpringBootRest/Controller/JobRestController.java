package com.Mahant.SpringBootRest.Controller;

import java.util.List;

import com.Mahant.SpringBootRest.Model.JobPost;
import com.Mahant.SpringBootRest.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class JobRestController {

    @Autowired
    private JobService service;


    @GetMapping("jobPosts")
//    @GetMapping(path = "jobPosts",produces = "application/xml")   // Negotiating that the it produce the content only in xml format
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();

    }

    @PostMapping("jobPost")
//    @PostMapping(path = "jobPost",consumes = "application/xml") // Content Negotiation it consumes only xml data
    public JobPost addPost(@RequestBody JobPost jobPost){
        service.addJobPost(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getPost(@PathVariable int postId){
        return service.getJob(postId);
    }

    @PutMapping("jobPost")
    public JobPost updatePost(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deletePost(@PathVariable int postId){
        return service.deleteJob(postId);
    }

    @GetMapping("load")                     // Popup the table with initial data
    public void LoadTheData(){
        service.load();
    }

    @GetMapping("jobPost/Keyword/{keyword}")
    public List<JobPost> search(@PathVariable("keyword") String keyword){
        return service.search(keyword);
    }

}