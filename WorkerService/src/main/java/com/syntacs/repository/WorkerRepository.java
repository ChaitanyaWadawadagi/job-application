package com.syntacs.repository;

import com.syntacs.model.Worker;
import com.syntacs.util.RegistrationSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {

    Optional<Worker> findByWorkerEmail(String email);
    Optional<Worker> findByAadhaarNumber(String aadhaarNumber);
    Optional<Worker> findByNfcCardId(String nfcCardId);
    
    List<Worker> findByLocation(String location);
    
    List<Worker> findByWorkerPhone(String phone);
    
    @Query("SELECT w FROM Worker w WHERE w.gigLevel >= :minGigLevel AND w.gigLevel <= :maxGigLevel")
    List<Worker> findByGigLevelRange(Double minGigLevel, Double maxGigLevel);
    
    List<Worker> findByRegistrationSource(RegistrationSource source);
}
