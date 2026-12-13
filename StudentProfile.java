package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.*;
import java.time.Instant;

/* Candidate profile: 1:1 with users.id. All ownership checks resolve via this userId. */
@Entity
@Table(name = "student_profiles")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;
    @Column(length = 100)
    private String headline;
    @Column(length = 255)
    private String photoPath;
    private Instant photoUpdatedAt;
    private LocalDate dateOfBirth;
    @Column(length = 20)
    private String gender;
    @Column(length = 255)
    private String address;
    @Column(length = 80)
    private String city;
    @Column(length = 80)
    private String state;
    @Column(length = 80)
    private String country;
    @Column(length = 12)
    private String pinCode;
    @Column(length = 255)
    private String resumePath;
    @Column(length = 180)
    private String resumeName;
    private Instant resumeUploadedAt;
    @Column(length = 1000)
    private String careerObjective;
    @Column(length = 2000)
    private String professionalSummary;
    @Column(length = 1000)
    private String careerGoals;
    @Column(length = 500)
    private String areasOfInterest;
    @Column(length = 200)
    private String preferredRoles;
    @Column(length = 40)
    private String preferredEmploymentType;
    @Column(length = 120)
    private String preferredLocation;
    @Column(length = 60)
    private String expectedSalary;
    @Column(length = 255)
    private String linkedinUrl;
    @Column(length = 255)
    private String githubUrl;
    @Column(length = 255)
    private String portfolioUrl;
    @Column(length = 255)
    private String personalWebsiteUrl;
    @Column(length = 255)
    private String otherLinks;
    private Instant updatedAt = Instant.now();

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long v) {
        userId = v;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String v) {
        headline = v;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String v) {
        photoPath = v;
    }

    public Instant getPhotoUpdatedAt() {
        return photoUpdatedAt;
    }

    public void setPhotoUpdatedAt(Instant v) {
        photoUpdatedAt = v;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate v) {
        dateOfBirth = v;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String v) {
        gender = v;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String v) {
        address = v;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String v) {
        city = v;
    }

    public String getState() {
        return state;
    }

    public void setState(String v) {
        state = v;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String v) {
        country = v;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String v) {
        pinCode = v;
    }

    public String getResumePath() {
        return resumePath;
    }

    public void setResumePath(String v) {
        resumePath = v;
    }

    public String getResumeName() {
        return resumeName;
    }

    public void setResumeName(String v) {
        resumeName = v;
    }

    public Instant getResumeUploadedAt() {
        return resumeUploadedAt;
    }

    public void setResumeUploadedAt(Instant v) {
        resumeUploadedAt = v;
    }

    public String getCareerObjective() {
        return careerObjective;
    }

    public void setCareerObjective(String v) {
        careerObjective = v;
    }

    public String getProfessionalSummary() {
        return professionalSummary;
    }

    public void setProfessionalSummary(String v) {
        professionalSummary = v;
    }

    public String getCareerGoals() {
        return careerGoals;
    }

    public void setCareerGoals(String v) {
        careerGoals = v;
    }

    public String getAreasOfInterest() {
        return areasOfInterest;
    }

    public void setAreasOfInterest(String v) {
        areasOfInterest = v;
    }

    public String getPreferredRoles() {
        return preferredRoles;
    }

    public void setPreferredRoles(String v) {
        preferredRoles = v;
    }

    public String getPreferredEmploymentType() {
        return preferredEmploymentType;
    }

    public void setPreferredEmploymentType(String v) {
        preferredEmploymentType = v;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public void setPreferredLocation(String v) {
        preferredLocation = v;
    }

    public String getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(String v) {
        expectedSalary = v;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String v) {
        linkedinUrl = v;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String v) {
        githubUrl = v;
    }

    public String getPortfolioUrl() {
        return portfolioUrl;
    }

    public void setPortfolioUrl(String v) {
        portfolioUrl = v;
    }

    public String getPersonalWebsiteUrl() {
        return personalWebsiteUrl;
    }

    public void setPersonalWebsiteUrl(String v) {
        personalWebsiteUrl = v;
    }

    public String getOtherLinks() {
        return otherLinks;
    }

    public void setOtherLinks(String v) {
        otherLinks = v;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant v) {
        updatedAt = v;
    }
}
