package com.application.jobapp.dto;

public class JobApplyResponse {
    private int userId;
    private JobPostDTO jobPost;

    public JobApplyResponse() {}

    public JobApplyResponse(int userId, JobPostDTO jobPost) {
        this.userId = userId;
        this.jobPost = jobPost;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public JobPostDTO getJobPost() {
        return jobPost;
    }

    public void setJobPost(JobPostDTO jobPost) {
        this.jobPost = jobPost;
    }
}
