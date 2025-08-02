package com.application.jobapp.controller;

import com.application.jobapp.model.JobPost;
import com.application.jobapp.service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000")
public class JobPostController {

    @Autowired
    private JobPostService service;

    @GetMapping
    public ResponseEntity<List<JobPost>> getAllJobs() {
        return ResponseEntity.ok(service.getAllJobs());
    }

    @GetMapping("/{postId}")
    public ResponseEntity<?> getJob(@PathVariable int postId) {
        JobPost job = service.getJob(postId);
        if (job.getPostId() == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found with ID: " + postId);
        }
        return ResponseEntity.ok(job);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPost>> searchByKeyword(@PathVariable String keyword) {
        return ResponseEntity.ok(service.search(keyword));
    }

    @PostMapping("/postjob")
    public ResponseEntity<JobPost> addJob(@RequestBody JobPost jobPost) {
        JobPost savedJob = service.addJob(jobPost);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedJob);
    }

    @PutMapping("/update/{postId}")
    public ResponseEntity<?> updateJob(@PathVariable int postId,@RequestBody JobPost jobPost) {
        JobPost updatedJob = service.updateJob(postId,jobPost);
        if (updatedJob == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found with ID: " + jobPost.getPostId());
        }
        return ResponseEntity.ok(updatedJob);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deleteJob(@PathVariable int postId) {
        boolean deleted = service.deleteJob(postId);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found with ID: " + postId);
        }
        return ResponseEntity.ok("Job deleted successfully");
    }

    @PostMapping("/load")
    public ResponseEntity<String> loadData() {
        service.load();
        return ResponseEntity.ok("Sample job data loaded successfully");
    }
}