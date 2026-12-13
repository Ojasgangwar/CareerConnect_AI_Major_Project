package com.careerconnect.repo;

import com.careerconnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByUserIdOrderByIdDesc(Long userId);

    @Modifying
    void deleteByUserIdAndId(Long userId, Long id);
}
