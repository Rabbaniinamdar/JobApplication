package com.application.jobapp.repository;

import com.application.jobapp.model.JobApply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplyRepo extends JpaRepository<JobApply, Long> {
    List<JobApply> findByUserId(int userId);
}
