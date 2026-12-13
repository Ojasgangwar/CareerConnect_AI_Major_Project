package com.careerconnect.model;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="external_job_applications", uniqueConstraints=@UniqueConstraint(columnNames={"user_id","source","external_job_id"}))
public class ExternalJobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User user; @Column(nullable=false,length=40) private String source;
 @Column(name="external_job_id",nullable=false,length=180) private String externalJobId;
 @Column(nullable=false) private String title; @Column(nullable=false) private String company; @Column(length=1500) private String applyUrl;
 private Instant trackedAt=Instant.now();
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;} public String getSource(){return source;} public void setSource(String v){source=v;}
 public String getExternalJobId(){return externalJobId;} public void setExternalJobId(String v){externalJobId=v;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getCompany(){return company;} public void setCompany(String v){company=v;} public String getApplyUrl(){return applyUrl;} public void setApplyUrl(String v){applyUrl=v;} public Instant getTrackedAt(){return trackedAt;}
}
