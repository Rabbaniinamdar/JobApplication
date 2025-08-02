package com.application.jobapp.repository;


import com.application.jobapp.model.JobApply;
import com.application.jobapp.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

    JobPost findJobPostByPostId(int jobPostId);
}
