package com.careerconnect.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="applications", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","job_id"}))
public class JobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User student;
 @ManyToOne(optional=false) private Job job;
 @Enumerated(EnumType.STRING) private ApplicationStatus status=ApplicationStatus.APPLIED;
 private Instant appliedAt=Instant.now();
 /* Soft-delete/archival: removed applications stay for audit + can be restored. */
 private boolean archived=false;
 private Instant archivedAt;
 @Column(name="application_code",nullable=false,unique=true,length=30) private String applicationCode;   /* legacy human-readable code */
 @Column(unique=true,length=40) private String trackingToken;
 @Column(length=255) private String resumeName; @Column(length=255) private String resumePath;
 @Column(length=255) private String coverLetterName; @Column(length=255) private String coverLetterPath;
 @Column(length=255) private String linkedinUrl; @Column(length=255) private String githubUrl; @Column(length=255) private String portfolioUrl;
 @Column(name="extra_answers",columnDefinition="TEXT") private String extraAnswers;
 @Column(length=30) private String source;
 @Column(name="last_status_at") private Instant lastStatusAt;
 @Column(length=1000) private String externalTrackingUrl;
 @Column(length=180) private String externalApplicationReference;
 private Instant lastStatusUpdatedAt=Instant.now();
 public Long getId(){return id;} public User getStudent(){return student;} public void setStudent(User v){student=v;}
 public Job getJob(){return job;} public void setJob(Job v){job=v;}
 public ApplicationStatus getStatus(){return status;} public void setStatus(ApplicationStatus v){status=v;}
 public Instant getAppliedAt(){return appliedAt;}
 public boolean isArchived(){return archived;} public void setArchived(boolean v){archived=v;}
 public Instant getArchivedAt(){return archivedAt;} public void setArchivedAt(Instant v){archivedAt=v;}
 public String getTrackingToken(){return trackingToken;} public void setTrackingToken(String v){trackingToken=v;}
 public String getExternalTrackingUrl(){return externalTrackingUrl;} public void setExternalTrackingUrl(String v){externalTrackingUrl=v;}
 public String getExternalApplicationReference(){return externalApplicationReference;} public void setExternalApplicationReference(String v){externalApplicationReference=v;}
 public Instant getLastStatusUpdatedAt(){return lastStatusUpdatedAt;} public void setLastStatusUpdatedAt(Instant v){lastStatusUpdatedAt=v;}
 public String getApplicationCode(){return applicationCode;} public void setApplicationCode(String v){applicationCode=v;}
 public String getResumeName(){return resumeName;} public void setResumeName(String v){resumeName=v;}
 public String getResumePath(){return resumePath;} public void setResumePath(String v){resumePath=v;}
 public String getCoverLetterName(){return coverLetterName;} public void setCoverLetterName(String v){coverLetterName=v;}
 public String getCoverLetterPath(){return coverLetterPath;} public void setCoverLetterPath(String v){coverLetterPath=v;}
 public String getLinkedinUrl(){return linkedinUrl;} public void setLinkedinUrl(String v){linkedinUrl=v;}
 public String getGithubUrl(){return githubUrl;} public void setGithubUrl(String v){githubUrl=v;}
 public String getPortfolioUrl(){return portfolioUrl;} public void setPortfolioUrl(String v){portfolioUrl=v;}
 public String getExtraAnswers(){return extraAnswers;} public void setExtraAnswers(String v){extraAnswers=v;}
 public String getSource(){return source;} public void setSource(String v){source=v;}
 public Instant getLastStatusAt(){return lastStatusAt;} public void setLastStatusAt(Instant v){lastStatusAt=v;}
}
