package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.Instant;

/* Academic record owned by a user; ownership enforced via userId equality. */
@Entity
@Table(name = "academic_records")
public class AcademicRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(length = 40)
    private String qualification;
    @Column(length = 120)
    private String courseName;
    @Column(length = 150)
    private String institution;
    @Column(length = 120)
    private String board;
    @Column(length = 120)
    private String specialization;
    @Column(length = 10)
    private String startYear;
    @Column(length = 10)
    private String passingYear;
    @Column(length = 20)
    private String score;
    @Column(length = 60)
    private String status;
    @Column(length = 5000)
    private String description;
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

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String v) {
        qualification = v;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String v) {
        courseName = v;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String v) {
        institution = v;
    }

    public String getBoard() {
        return board;
    }

    public void setBoard(String v) {
        board = v;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String v) {
        specialization = v;
    }

    public String getStartYear() {
        return startYear;
    }

    public void setStartYear(String v) {
        startYear = v;
    }

    public String getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(String v) {
        passingYear = v;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String v) {
        score = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        status = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
