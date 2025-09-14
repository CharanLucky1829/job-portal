package com.job_portal.Controller;

import com.job_portal.DTO.JobseekerDTO;
import com.job_portal.Entity.JobSeeker;
import com.job_portal.Service.JobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/jobseekers")
public class JobSeekerController {
    @Autowired
    private JobSeekerService jobSeekerService;

    @PostMapping("/createProfile/{userId}")
    public ResponseEntity<JobSeeker>createJobSeekerProfile(@RequestBody JobseekerDTO dto, Long userId){
        return ResponseEntity.ok(jobSeekerService.createJobSeekerProfile(userId,dto));
    }

    @GetMapping("/getProfile/{userId}")
    public ResponseEntity<JobSeeker>getJobSeekerProfile(@PathVariable Long userId){
        return ResponseEntity.ok(jobSeekerService.getJobSeekerProfile(userId));
    }
}
