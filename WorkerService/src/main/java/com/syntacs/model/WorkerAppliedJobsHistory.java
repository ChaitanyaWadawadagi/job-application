package com.syntacs.model;

import com.yourcompany.yourapp.enums.ApplicationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.sql.Timestamp;

@Entity
@Table(name = "worker_applied_jobs_history")
public class WorkerAppliedJobsHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appliedHistoryId;

    @ManyToOne
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    @NotNull
    private Long jobId;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;

    @CreationTimestamp
    private Timestamp appliedAt;

    @UpdateTimestamp
    private Timestamp updatedAt;
    
    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    @Size(max = 50)
    private String createdBy;

    @Size(max = 50)
    private String updatedBy;

    // Getters and Setters...
}