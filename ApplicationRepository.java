package com.careerconnect.repo;
import com.careerconnect.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; import java.util.Optional;
public interface ApplicationRepository extends JpaRepository<JobApplication,Long> {
 List<JobApplication> findByStudentIdOrderByAppliedAtDesc(Long id);
 List<JobApplication> findByJobIdOrderByAppliedAtDesc(Long id);
 boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
 List<JobApplication> findByStudentIdAndArchivedFalseOrderByAppliedAtDesc(Long studentId);
 List<JobApplication> findByStudentIdAndArchivedTrueOrderByArchivedAtDesc(Long studentId);
 Optional<JobApplication> findByIdAndStudentId(Long id, Long studentId);
 Optional<JobApplication> findByTrackingToken(String token);
}
