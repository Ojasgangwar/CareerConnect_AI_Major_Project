package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.Instant;

/* Immutable audit trail: one row per actual status transition. Nothing is auto-created. */
@Entity
@Table(name = "application_status_history")
public class ApplicationStatusHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "application_id", nullable = false)
    private Long applicationId;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status;
    @Column(length = 60)
    private String changedBy; /* email of the acting user (STUDENT/RECRUITER/ADMIN) */
    private Instant changedAt = Instant.now();

    public Long getId() {
        return id;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long v) {
        applicationId = v;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus v) {
        status = v;
    }

    public String getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(String v) {
        changedBy = v;
    }

    public Instant getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Instant v) {
        changedAt = v;
    }
}
