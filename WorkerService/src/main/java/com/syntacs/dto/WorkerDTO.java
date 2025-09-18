package com.syntacs.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.syntacs.util.NfcCardStatus;
import com.syntacs.util.RegistrationSource;

@Data
public class WorkerDTO {
    private Long workerId;
    private String workerName;
    private LocalDate birthDate;
    private String workerEmail;
    private String workerPhone;
    private String nfcCardId;
    private NfcCardStatus nfcCardStatus;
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
    private RegistrationSource registrationSource;
    private Long kioskCentreId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Nested DTOs
    private List<WorkerSkillDTO> skills;
    private List<WorkerDocumentDTO> documents;
    public String getWorkerPasswordHash() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWorkerPasswordHash'");
    }
}
