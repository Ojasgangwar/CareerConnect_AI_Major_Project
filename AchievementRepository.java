package com.careerconnect.repo;

import com.careerconnect.model.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import java.util.List;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByUserIdOrderByIdDesc(Long userId);

    @Modifying
    void deleteByUserIdAndId(Long userId, Long id);
}
