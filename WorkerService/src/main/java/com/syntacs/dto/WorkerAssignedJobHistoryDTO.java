package com.jobatm.worker.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorkerAssignedJobHistoryDTO {
    private Long assignedHistoryId;
    private Long workerId;
    private Long jobId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String completionStatus; // ASSIGNED, IN_PROGRESS, COMPLETED
    private Double employerRating;
    private String feedback;
    private Double wagePaid;
    private String attendanceStatus; // PRESENT, ABSENT, LATE
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
