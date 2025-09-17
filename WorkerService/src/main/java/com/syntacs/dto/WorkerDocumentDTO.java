package com.jobatm.worker.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorkerDocumentDTO {
    private Long documentId;
    private Long workerId;
    private String documentType;
    private String documentNumber;
    private String verificationStatus; // PENDING, VERIFIED, REJECTED
    private Long verifiedBy;
    private LocalDateTime verifiedAt;
    private String rejectionReason;
    private LocalDateTime createdAt;
}
