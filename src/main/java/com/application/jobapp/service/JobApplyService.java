package com.application.jobapp.service;

import com.application.jobapp.dto.JobApplyResponse;
import com.application.jobapp.dto.JobPostDTO;
import com.application.jobapp.exception.ResourceNotFoundException;
import com.application.jobapp.model.JobApply;
import com.application.jobapp.model.JobPost;
import com.application.jobapp.model.User;
import com.application.jobapp.repository.JobApplyRepo;
import com.application.jobapp.repository.JobPostRepository;
import com.application.jobapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobApplyService {

    @Autowired
    private JobApplyRepo jobApplyRepo;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobPostRepository jobPostRepository;

    public JobApplyResponse getJobApplyById(Long id) {
        JobApply jobApply = jobApplyRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application with ID " + id + " not found"));

        return buildJobApplyResponse(jobApply);
    }

    public List<JobApplyResponse> getAppliedJobs() {
        String username = getCurrentUsername();
        User user = userRepository.findByUsername(username);
        int userId = user.getId();

        List<JobApply> applications = jobApplyRepo.findByUserId(userId);
        List<JobApplyResponse> responseList = new ArrayList<>();

        for (JobApply apply : applications) {
            responseList.add(buildJobApplyResponse(apply));
        }

        return responseList;
    }

    public String applyJob(int jobPostId) {
        String username = getCurrentUsername();
        User user = userRepository.findByUsername(username);

        JobPost jobPost = jobPostRepository.findJobPostByPostId(jobPostId);
        if (jobPost == null) {
            throw new ResourceNotFoundException("Job post not found with ID: " + jobPostId);
        }

        JobApply jobApply = new JobApply();
        jobApply.setUserId(user.getId());
        jobApply.setJobPost(jobPost);
        jobApplyRepo.save(jobApply);

        return "Job application saved successfully";
    }

    public String withdrawJob(Long id) {
        JobApply jobApply = jobApplyRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cannot withdraw. Job application with ID " + id + " not found"));
        jobApplyRepo.delete(jobApply);
        return "Job application withdrawn successfully";
    }

    private JobApplyResponse buildJobApplyResponse(JobApply jobApply) {
        JobPost jobPost = jobApply.getJobPost();

        JobPostDTO dto = new JobPostDTO();
        dto.setPostId(jobPost.getPostId());
        dto.setPostProfile(jobPost.getPostProfile());
        dto.setPostDesc(jobPost.getPostDesc());
        dto.setReqExperience(jobPost.getReqExperience());
        dto.setPostTechStack(jobPost.getPostTechStack());
        return new JobApplyResponse(jobApply.getUserId(), dto);
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}
