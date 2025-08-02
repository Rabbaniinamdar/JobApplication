package com.application.jobapp.dto;

import com.application.jobapp.model.JobPost;
import com.application.jobapp.model.User;
import jakarta.persistence.*;

public class JobApplyRequest {

    private int jobPostId;

    public int getJobPostId() {
        return jobPostId;
    }

    public void setJobPostId(int jobPostId) {
        this.jobPostId = jobPostId;
    }
}
