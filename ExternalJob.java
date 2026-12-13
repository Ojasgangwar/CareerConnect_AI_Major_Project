package com.careerconnect.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "external_jobs", uniqueConstraints = @UniqueConstraint(columnNames = { "source",
        "external_id" }), indexes = { @Index(name = "idx_extjob_fetched", columnList = "fetched_at"),
                @Index(name = "idx_extjob_status", columnList = "status") })
public class ExternalJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 40)
    private String source;
    @Column(name = "external_id", nullable = false, length = 180)
    private String externalId;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String company;
    @Lob
    private String description;
    private String location;
    private String employmentType;
    private String salaryRange;
    @Column(length = 1000)
    private String requiredSkills;
    @Column(length = 1500)
    private String applyUrl;
    /* lifecycle timestamps per daily-sync spec */
    private Instant publishedAt; // provider's original posting date
    private Instant fetchedAt = Instant.now(); // last synchronized date
    @Column(name = "first_discovered_at")
    private Instant firstDiscoveredAt = Instant.now();
    @Column(name = "last_updated_at")
    private Instant lastUpdatedAt = Instant.now();
    /*
     * status: ACTIVE (searchable), PENDING_REVIEW (unverified), EXPIRED (hidden
     * from search, history kept)
     */
    @Column(nullable = false, length = 20)
    private String status = "ACTIVE";
    private Instant expiresAt;
    @Column(nullable = false)
    private boolean indiaEligible = true;
    /* first-discovered during the LATEST sync run → "Newly Posted" label */
    @Column(nullable = false)
    private boolean newlyPosted = true;

    public Long getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String v) {
        source = v;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String v) {
        externalId = v;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String v) {
        title = v;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String v) {
        company = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String v) {
        location = v;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String v) {
        employmentType = v;
    }

    public String getSalaryRange() {
        return salaryRange;
    }

    public void setSalaryRange(String v) {
        salaryRange = v;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(String v) {
        requiredSkills = v;
    }

    public String getApplyUrl() {
        return applyUrl;
    }

    public void setApplyUrl(String v) {
        applyUrl = v;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(Instant v) {
        publishedAt = v;
    }

    public Instant getFetchedAt() {
        return fetchedAt;
    }

    public void setFetchedAt(Instant v) {
        fetchedAt = v;
    }

    public Instant getFirstDiscoveredAt() {
        return firstDiscoveredAt;
    }

    public void setFirstDiscoveredAt(Instant v) {
        firstDiscoveredAt = v;
    }

    public Instant getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(Instant v) {
        lastUpdatedAt = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        status = v;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant v) {
        expiresAt = v;
    }

    public boolean isIndiaEligible() {
        return indiaEligible;
    }

    public void setIndiaEligible(boolean v) {
        indiaEligible = v;
    }

    public boolean isNewlyPosted() {
        return newlyPosted;
    }

    public void setNewlyPosted(boolean v) {
        newlyPosted = v;
    }
}
