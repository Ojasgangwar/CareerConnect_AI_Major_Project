package com.careerconnect.repo;
import com.careerconnect.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface JobRepository extends JpaRepository<Job,Long> { List<Job> findByStatusOrderByCreatedAtDesc(JobStatus status); List<Job> findByCreatedByIdOrderByCreatedAtDesc(Long id); }
