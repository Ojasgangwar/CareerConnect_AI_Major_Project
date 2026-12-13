package com.careerconnect.repo;
import com.careerconnect.model.OtpChallenge;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface OtpChallengeRepository extends JpaRepository<OtpChallenge,Long> { Optional<OtpChallenge> findTopByUserIdAndPurposeOrderByIdDesc(Long userId,String purpose); void deleteByUserIdAndPurpose(Long userId,String purpose); }
