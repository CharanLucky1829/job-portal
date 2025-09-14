package com.job_portal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.DTO.RecruiterDTO;
import com.job_portal.Entity.Recruiter;
import com.job_portal.Repository.RecruiterRepository;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepo;


    public Recruiter createOrUpdateProfile(Long userId,RecruiterDTO dto) {

        Recruiter recruiter = new Recruiter();

        recruiter.setUserid(userId);
        recruiter.setEmail(dto.email);
        recruiter.setContactnumber(dto.contactNumber);
        recruiter.setCompanyName(dto.companyName);
        recruiter.setWebsite(dto.website);


        return recruiterRepo.save(recruiter);
    }

    public Recruiter getbyUserId(Long userId) {
        return recruiterRepo.findByuserId(userId).orElseThrow(()-> new RuntimeException("Recruiter not found"));
    }
}
