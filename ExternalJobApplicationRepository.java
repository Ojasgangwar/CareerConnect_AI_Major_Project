package com.careerconnect.repo;
import com.careerconnect.model.ExternalJobApplication; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface ExternalJobApplicationRepository extends JpaRepository<ExternalJobApplication,Long> {
 Optional<ExternalJobApplication> findByUser_IdAndSourceAndExternalJobId(Long userId,String source,String externalJobId);
}
