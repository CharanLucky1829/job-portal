package com.job_portal.Service;

import com.job_portal.DTO.JobseekerDTO;
import com.job_portal.Entity.JobSeeker;
import com.job_portal.Repository.JobSeekerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.attribute.standard.JobName;

@Service
public class JobSeekerService {
    @Autowired
    private JobSeekerRepo jobSeekerRepo;

    public JobSeeker createJobSeekerProfile(Long userId, JobseekerDTO dto){
        JobSeeker jobSeeker= new JobSeeker();
        jobSeeker.setJobSeekerFullName(dto.getJobSeekerFullName());
        jobSeeker.setJobSeekerEmail(dto.getJobSeekerEmail());
        jobSeeker.setUniversityName(dto.getUniversityName());
        jobSeeker.setEducationalStream(dto.getEducationalStream());
        jobSeeker.setPassoutYear(dto.getPassoutYear());
        jobSeeker.setResumeUrl(dto.getResumeUrl());
        jobSeeker.setCertificateJpg(dto.getCertificateJpg());

        return jobSeekerRepo.save(jobSeeker);

    }

    public JobSeeker getJobSeekerProfile(Long userId){
        return jobSeekerRepo.findByUserId(userId)
                .orElseThrow(()-> new RuntimeException(("Jobseeker not found")));
    }
}
