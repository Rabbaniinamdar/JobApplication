package com.application.jobapp.controller;

import com.application.jobapp.dto.JobApplyResponse;
import com.application.jobapp.service.JobApplyService;
import com.application.jobapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(origins = "http://localhost:3000")
public class JobApplyController {

    @Autowired
    private JobApplyService jobApplyService;

    @GetMapping("jobApply/{id}")
    public ResponseEntity<?> getJobApply(@PathVariable Long id) {
        try {
            JobApplyResponse response = jobApplyService.getJobApplyById(id);
            return ResponseEntity.ok(response);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("appliedJobs")
    public ResponseEntity<List<JobApplyResponse>> getAppliedJobs() {
        List<JobApplyResponse> jobs = jobApplyService.getAppliedJobs();
        return ResponseEntity.ok(jobs);
    }

    @PostMapping("applyJob/{jobPostId}")
    public ResponseEntity<String> applyJob(@PathVariable int jobPostId) {
        try {
            String message = jobApplyService.applyJob(jobPostId);
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("withdrawJob/{id}")
    public ResponseEntity<String> withdrawJob(@PathVariable Long id) {
        try {
            String message = jobApplyService.withdrawJob(id);
            return ResponseEntity.ok(message);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
