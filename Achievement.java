package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.*;
import java.time.Instant;

@Entity
@Table(name = "achievements")
public class Achievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(length = 150)
    private String title;
    @Column(length = 60)
    private String category;
    @Column(length = 150)
    private String organization;
    @Column(length = 5000)
    private String description;
    private LocalDate date;
    @Column(length = 255)
    private String certificatePath;
    @Column(length = 180)
    private String certificateName;
    private Instant certificateUploadedAt;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String v) {
        title = v;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String v) {
        category = v;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String v) {
        organization = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate v) {
        date = v;
    }

    public String getCertificatePath() {
        return certificatePath;
    }

    public void setCertificatePath(String v) {
        certificatePath = v;
    }

    public String getCertificateName() {
        return certificateName;
    }

    public void setCertificateName(String v) {
        certificateName = v;
    }

    public Instant getCertificateUploadedAt() {
        return certificateUploadedAt;
    }

    public void setCertificateUploadedAt(Instant v) {
        certificateUploadedAt = v;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
