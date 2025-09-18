package com.syntacs.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.syntacs.util.CompletionStatus;

import java.sql.Timestamp;
@Data
@Entity
@Table(name = "worker_assigned_jobs_history")
public class WorkerAssignedJobsHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignedHistoryId;

    @ManyToOne
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    @NotNull
    private Long jobId;

    private Timestamp startDate;

    private Timestamp endDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CompletionStatus completionStatus;

    private Double employerRating;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    private Double wagePaid;


    @CreationTimestamp
    private Timestamp createdAt;

    @UpdateTimestamp
    private Timestamp updatedAt;

    @Size(max = 50)
    private String createdBy;

    @Size(max = 50)
    private String updatedBy;

    @PrePersist
    @PreUpdate
    public void validateAssignedDates() {
        if (startDate != null && endDate != null && startDate.after(endDate)) {
            throw new IllegalArgumentException("start_date must be before or same as end_date");
        }
    }

    // Getters and Setters...
}