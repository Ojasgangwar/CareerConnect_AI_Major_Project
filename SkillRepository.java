package com.careerconnect.repo;

import com.careerconnect.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByUserIdOrderByIdDesc(Long userId);

    @Modifying
    void deleteByUserIdAndId(Long userId, Long id);
}
