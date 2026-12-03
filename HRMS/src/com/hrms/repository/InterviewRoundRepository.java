package com.hrms.repository;

import com.hrms.entity.InterviewRound;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InterviewRoundRepository extends JpaRepository<InterviewRound, UUID> {
    List<InterviewRound> findByCandidateId(UUID candidateId);
    List<InterviewRound> findByCandidateIdOrderByRoundNumberAsc(UUID candidateId);
    List<InterviewRound> findByCandidateIdOrderByScheduledDateAsc(UUID candidateId);
}
