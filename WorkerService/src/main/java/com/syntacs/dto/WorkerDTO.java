package com.jobatm.worker.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class WorkerDTO {
    private Long workerId;
    private String workerName;
    private LocalDate birthDate;
    private String workerEmail;
    private String workerPhone;
    private String nfcCardId;
    private String nfcCardStatus;
    private String aadhaarNumber;
    private String panNumber;
    private Boolean isVerified;
    private String preferredLanguage;
    private String location;
    private Integer preferredTravelDistance;
    private String workCategory;
    private Double gigLevel;
    private Double minWageRange;
    private Double maxWageRange;
    private Double jobAcceptanceRate;
    private Double jobCompletionRate;
    private String registrationSource;
    private Long kioskCentreId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Nested DTOs
    private List<WorkerSkillDTO> skills;
    private List<WorkerDocumentDTO> documents;
}
