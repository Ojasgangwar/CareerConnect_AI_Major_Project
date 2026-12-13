package com.careerconnect.repo;

import com.careerconnect.model.ExternalJob;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ExternalJobRepository extends JpaRepository<ExternalJob, Long> {
    Optional<ExternalJob> findBySourceAndExternalId(String source, String externalId);

    List<ExternalJob> findTop1000ByOrderByFetchedAtDesc();

    List<ExternalJob> findByStatusOrderByFetchedAtDesc(String status);

    long countByStatus(String status);
 @org.springframework.data.jpa.repository.Query("select count(j) from ExternalJob j where j.newlyPosted=true and j.status='ACTIVE'")
 long countByStatusAndNewly(String status);

    List<ExternalJob> findByNewlyPostedTrue();

    long countByNewlyPostedTrue();

    @org.springframework.transaction.annotation.Transactional
    List<ExternalJob> findByStatusAndFetchedAtBefore(String status, java.time.Instant cutoff);

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query("update ExternalJob j set j.newlyPosted=false where j.newlyPosted=true")
    int clearNewlyPostedFlags();

    @org.springframework.transaction.annotation.Transactional
    long deleteByFetchedAtBefore(java.time.Instant cutoff);
}
