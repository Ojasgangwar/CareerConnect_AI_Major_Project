package com.careerconnect.repo;

import com.careerconnect.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findByUserIdOrderByIdDesc(Long userId);

    @Modifying
    void deleteByUserIdAndId(Long userId, Long id);
}
