package com.syntacs.dto;

import lombok.Data;
import java.time.LocalDateTime;

import com.syntacs.util.CompletionStatus;

@Data
public class WorkerAssignedJobHistoryDTO {
    private Long assignedHistoryId;
    private Long workerId;
    private Long jobId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private CompletionStatus completionStatus; // ASSIGNED, IN_PROGRESS, COMPLETED
    private Double employerRating;
    private String feedback;
    private Double wagePaid;
    private String attendanceStatus; // PRESENT, ABSENT, LATE
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
