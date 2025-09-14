package com.job_portal.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.job_portal.Entity.Recruiter;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter,Long> {

    Optional<Recruiter>findByuserId(Long userId);
    Optional<Recruiter>findByEmail(String email);
}


