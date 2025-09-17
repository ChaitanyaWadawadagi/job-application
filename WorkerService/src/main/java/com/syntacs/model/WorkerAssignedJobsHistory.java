package com.syntacs.model;

import com.yourcompany.yourapp.enums.CompletionStatus;
import com.yourcompany.yourapp.enums.AttendanceStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.sql.Timestamp;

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

    @Enumerated(EnumType.STRING)
    private AttendanceStatus attendanceStatus;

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