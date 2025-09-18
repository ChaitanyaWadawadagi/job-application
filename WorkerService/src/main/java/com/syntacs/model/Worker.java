package com.syntacs.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.syntacs.util.NfcCardStatus;
import com.syntacs.util.RegistrationSource;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.Set;
@Data
@Entity
@Table(name = "workers")
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workerId;

    @NotBlank(message = "Worker name cannot be blank")
    @Size(max = 255)
    private String workerName;

    @NotNull(message = "Birth date cannot be null")
    private LocalDate birthDate;

    @Email(message = "Worker email should be valid")
    @Size(max = 255)
    private String workerEmail;

    @NotBlank(message = "Worker phone cannot be blank")
    @Size(max = 20)
    private String workerPhone;

    @NotBlank(message = "Password hash cannot be blank")
    @Size(max = 60)
    private String workerPasswordHash;

    @Size(max = 100)
    @Column(unique = true)
    private String nfcCardId;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('PENDING', 'GENERATED', 'ACTIVE', 'BLOCKED') DEFAULT 'PENDING'")
    private NfcCardStatus nfcCardStatus = NfcCardStatus.PENDING;

    @NotBlank(message = "Aadhaar number cannot be blank")
    @Size(max = 12)
    @Column(unique = true, nullable = false)
    private String aadhaarNumber;

    @Size(max = 10)
    private String panNumber;

    @Column(columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isVerified = false;

    @Size(max = 50)
    private String preferredLanguage = "English";

    @NotBlank(message = "Location cannot be blank")
    @Size(max = 255)
    private String location;

    private Integer preferredTravelDistance;

    @NotBlank(message = "Work category cannot be blank")
    @Size(max = 100)
    private String workCategory;

    @Column(columnDefinition = "DOUBLE DEFAULT 1.0")
    private Double gigLevel = 1.0;

    @NotNull(message = "Minimum wage range cannot be null")
    private Double minWageRange;

    @NotNull(message = "Maximum wage range cannot be null")
    private Double maxWageRange;

    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double jobAcceptanceRate = 0.0;
    
    @Column(columnDefinition = "DOUBLE DEFAULT 0.0")
    private Double jobCompletionRate = 0.0;

    @NotNull(message = "Registration source cannot be null")
    @Enumerated(EnumType.STRING)
    private RegistrationSource registrationSource;

    private Long kioskCentreId;

    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;

    @UpdateTimestamp
    private Timestamp updatedAt;

    @Size(max = 50)
    private String createdBy;

    @Size(max = 50)
    private String updatedBy;

    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<WorkerSkill> skills = new HashSet<>();
    
    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL)
    private Set<WorkerAppliedJobsHistory> appliedJobs = new HashSet<>();

    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL)
    private Set<WorkerAssignedJobsHistory> assignedJobs = new HashSet<>();
    
    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<WorkerDocument> documents = new HashSet<>();
    
    @OneToMany(mappedBy = "worker", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<WorkerLocationHistory> locationHistory = new HashSet<>();

    @PrePersist
    @PreUpdate
    public void validateWageRange() {
        if (minWageRange != null && maxWageRange != null && minWageRange >= maxWageRange) {
            throw new IllegalArgumentException("min_wage_range must be less than max_wage_range");
        }
    }

    // Getters and Setters...
    
    public int getAge() {
        if (this.birthDate == null) {
            return -1;
        }
        return Period.between(this.birthDate, LocalDate.now()).getYears();
    }
}