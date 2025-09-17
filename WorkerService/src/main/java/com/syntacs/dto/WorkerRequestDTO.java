package com.syntacs.jobatm.WorkerService.dto;

import com.yourcompany.yourapp.enums.RegistrationSource;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class WorkerRequestDTO {

    @NotBlank
    private String workerName;

    @NotNull
    private LocalDate birthDate;

    @NotBlank
    private String workerPhone;

    @Email
    private String workerEmail;

    @NotBlank
    private String workerPasswordHash;

    @NotBlank
    private String location;

    @NotBlank
    private String workCategory;

    private Integer preferredTravelDistance;

    private Double minWageRange;

    private Double maxWageRange;

    private RegistrationSource registrationSource; // SELF or KIOSK

    private Long kioskCentreId; // If registered through kiosk

    // Getters & Setters

    public String getWorkerName() { return workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getWorkerPhone() { return workerPhone; }
    public void setWorkerPhone(String workerPhone) { this.workerPhone = workerPhone; }

    public String getWorkerEmail() { return workerEmail; }
    public void setWorkerEmail(String workerEmail) { this.workerEmail = workerEmail; }

    public String getWorkerPasswordHash() { return workerPasswordHash; }
    public void setWorkerPasswordHash(String workerPasswordHash) { this.workerPasswordHash = workerPasswordHash; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getWorkCategory() { return workCategory; }
    public void setWorkCategory(String workCategory) { this.workCategory = workCategory; }

    public Integer getPreferredTravelDistance() { return preferredTravelDistance; }
    public void setPreferredTravelDistance(Integer preferredTravelDistance) { this.preferredTravelDistance = preferredTravelDistance; }

    public Double getMinWageRange() { return minWageRange; }
    public void setMinWageRange(Double minWageRange) { this.minWageRange = minWageRange; }

    public Double getMaxWageRange() { return maxWageRange; }
    public void setMaxWageRange(Double maxWageRange) { this.maxWageRange = maxWageRange; }

    public RegistrationSource getRegistrationSource() { return registrationSource; }
    public void setRegistrationSource(RegistrationSource registrationSource) { this.registrationSource = registrationSource; }

    public Long getKioskCentreId() { return kioskCentreId; }
    public void setKioskCentreId(Long kioskCentreId) { this.kioskCentreId = kioskCentreId; }
}
