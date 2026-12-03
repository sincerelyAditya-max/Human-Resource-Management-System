package com.hrms.repository;

import com.hrms.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, UUID> {
    List<Candidate> findByOverallStatus(String status);
    Optional<Candidate> findByEmail(String email);
    Optional<Candidate> findByEmailIgnoreCase(String email);
    boolean existsByEmail(String email);
}
