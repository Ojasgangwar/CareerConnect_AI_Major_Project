package com.careerconnect.repo;

import com.careerconnect.model.ApplicationStatusHistory;
import com.careerconnect.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ApplicationStatusHistoryRepository extends JpaRepository<ApplicationStatusHistory, Long> {
    List<ApplicationStatusHistory> findByApplicationIdOrderByChangedAtAsc(Long applicationId);

    Optional<ApplicationStatusHistory> findTopByApplicationIdOrderByChangedAtDesc(Long applicationId);
}
