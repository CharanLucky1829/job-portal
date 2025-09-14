package com.job_portal.Entity;

import jakarta.persistence.*;

import java.awt.*;

@Entity
@Table(name = "jobseeker")
public class JobSeeker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String jobSeekerFullName;
    private String jobSeekerEmail;
    private String UniversityName;
    private String EducationalStream;
    private String passoutYear;
    private String skills;
    private String resumeUrl;
    private String certificateJpg;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobSeekerFullName() {
        return jobSeekerFullName;
    }

    public void setJobSeekerFullName(String jobSeekerFullName) {
        this.jobSeekerFullName = jobSeekerFullName;
    }

    public String getJobSeekerEmail() {
        return jobSeekerEmail;
    }

    public void setJobSeekerEmail(String jobSeekerEmail) {
        this.jobSeekerEmail = jobSeekerEmail;
    }

    public String getUniversityName() {
        return UniversityName;
    }

    public void setUniversityName(String universityName) {
        UniversityName = universityName;
    }

    public String getEducationalStream() {
        return EducationalStream;
    }

    public void setEducationalStream(String educationalStream) {
        EducationalStream = educationalStream;
    }

    public String getPassoutYear() {
        return passoutYear;
    }

    public void setPassoutYear(String passoutYear) {
        this.passoutYear = passoutYear;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skill) {
        this.skills = skill;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getCertificateJpg() {
        return certificateJpg;
    }

    public void setCertificateJpg(String certificateJpg) {
        this.certificateJpg = certificateJpg;
    }
}
