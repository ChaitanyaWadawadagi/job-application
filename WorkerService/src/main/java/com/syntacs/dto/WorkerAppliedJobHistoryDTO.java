package com.jobatm.worker.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorkerAppliedJobHistoryDTO {
    private Long appliedHistoryId;
    private Long workerId;
    private Long jobId;
    private String applicationStatus;  // PENDING, APPROVED, REJECTED, etc.
    private LocalDateTime appliedAt;
    private LocalDateTime updatedAt;
    private String rejectionReason;
}
