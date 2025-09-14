package com.job_portal.Repository;

import com.job_portal.Entity.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JobSeekerRepo extends JpaRepository<JobSeeker , Long> {

    Optional<JobSeeker> findByUserId(Long userId);
}
