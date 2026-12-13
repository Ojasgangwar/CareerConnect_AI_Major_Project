package com.careerconnect.model;
import jakarta.persistence.*; import java.time.*; import java.time.Instant;
@Entity @Table(name="experiences")
public class Experience {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="user_id",nullable=false) private Long userId;
 @Column(length=120) private String title; @Column(length=120) private String organization;
 @Column(length=40) private String employmentType; @Column(length=120) private String location;
 private LocalDate startDate; private LocalDate endDate; private boolean currentlyWorking;
 @Column(length=5000) private String responsibilities; @Column(length=255) private String technologies;
 @Column(length=5000) private String description; @Column(length=20) private String type="JOB";
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getOrganization(){return organization;} public void setOrganization(String v){organization=v;}
 public String getEmploymentType(){return employmentType;} public void setEmploymentType(String v){employmentType=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
 public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;}
 public boolean isCurrentlyWorking(){return currentlyWorking;} public void setCurrentlyWorking(boolean v){currentlyWorking=v;}
 public String getResponsibilities(){return responsibilities;} public void setResponsibilities(String v){responsibilities=v;}
 public String getTechnologies(){return technologies;} public void setTechnologies(String v){technologies=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
 public Instant getCreatedAt(){return createdAt;}
}
