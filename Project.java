package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.*;
import java.time.Instant;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(length = 150)
    private String name;
    @Column(length = 5000)
    private String description;
    @Column(length = 255)
    private String technologies;
    private LocalDate startDate;
    private LocalDate endDate;
    @Column(length = 80)
    private String role;
    @Column(length = 255)
    private String projectUrl;
    @Column(length = 255)
    private String githubUrl;
    @Column(length = 255)
    private String demoUrl;
    private Instant createdAt = Instant.now();

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long v) {
        userId = v;
    }

    public String getName() {
        return name;
    }

    public void setName(String v) {
        name = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public String getTechnologies() {
        return technologies;
    }

    public void setTechnologies(String v) {
        technologies = v;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate v) {
        startDate = v;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate v) {
        endDate = v;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String v) {
        role = v;
    }

    public String getProjectUrl() {
        return projectUrl;
    }

    public void setProjectUrl(String v) {
        projectUrl = v;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String v) {
        githubUrl = v;
    }

    public String getDemoUrl() {
        return demoUrl;
    }

    public void setDemoUrl(String v) {
        demoUrl = v;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
