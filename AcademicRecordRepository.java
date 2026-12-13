package com.careerconnect.repo;

import com.careerconnect.model.AcademicRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import java.util.List;

public interface AcademicRecordRepository extends JpaRepository<AcademicRecord, Long> {
    List<AcademicRecord> findByUserIdOrderByIdDesc(Long userId);

    @Modifying
    void deleteByUserIdAndId(Long userId, Long id);
}
