package com.application.jobapp.service;

import com.application.jobapp.model.JobPost;
import com.application.jobapp.repository.JobPostRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobPostService {

    @Autowired
    private JobPostRepository repo;

    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    public JobPost addJob(JobPost jobPost) {
        return repo.save(jobPost);
    }

    public JobPost getJob(int postId) {
        return repo.findById(postId).orElse(new JobPost());
    }
    public JobPost updateJob(int postId, JobPost updatedData) {
        JobPost existingJob = repo.findById(postId)
                .orElseThrow(() -> new RuntimeException("JobPost not found"));

        // Update fields manually
        existingJob.setPostDesc(updatedData.getPostDesc());
        existingJob.setPostProfile(updatedData.getPostProfile());
        existingJob.setPostTechStack(updatedData.getPostTechStack());
        existingJob.setReqExperience(updatedData.getReqExperience());

        return repo.save(existingJob); // save managed entity
    }

    @Transactional
    public boolean deleteJob(int postId) {
        if (repo.existsById(postId)) {
            repo.deleteById(postId);
            return true;
        }
        return false;
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }

    public void load() {
        List<JobPost> jobs = new ArrayList<>(List.of(
                new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3,
                        List.of("Java", "Spring", "SQL", "API")),
                new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5,
                        List.of("Python", "Machine Learning", "TensorFlow", "API")),
                new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.", 2,
                        List.of("JavaScript", "React", "CSS", "API")),
                new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4,
                        List.of("Cisco", "Routing", "Firewalls")),
                new JobPost(5, "UX Designer", "Shape the user experience with your creative design skills.", 3,
                        List.of("UI/UX Design", "Adobe XD", "Prototyping"))
        ));

        repo.saveAll(jobs);
    }
}
