package com.syntacs.jobatm.WorkerService.dto;

import com.yourcompany.yourapp.enums.NfcCardStatus;
import com.yourcompany.yourapp.enums.RegistrationSource;

import java.time.LocalDate;

public class WorkerResponseDTO {

    private Long workerId;
    private String workerName;
    private LocalDate birthDate;
    private String workerPhone;
    private String workerEmail;
    private String location;
    private String workCategory;
    private Double gigLevel;
    private NfcCardStatus nfcCardStatus;
    private RegistrationSource registrationSource;
    private Boolean isVerified;
    private Long kioskCentreId;

    // Getters & Setters

    public Long getWorkerId() { return workerId; }
    public void setWorkerId(Long workerId) { this.workerId = workerId; }

    public String getWorkerName() { return workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getWorkerPhone() { return workerPhone; }
    public void setWorkerPhone(String workerPhone) { this.workerPhone = workerPhone; }

    public String getWorkerEmail() { return workerEmail; }
    public void setWorkerEmail(String workerEmail) { this.workerEmail = workerEmail; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getWorkCategory() { return workCategory; }
    public void setWorkCategory(String workCategory) { this.workCategory = workCategory; }

    public Double getGigLevel() { return gigLevel; }
    public void setGigLevel(Double gigLevel) { this.gigLevel = gigLevel; }

    public NfcCardStatus getNfcCardStatus() { return nfcCardStatus; }
    public void setNfcCardStatus(NfcCardStatus nfcCardStatus) { this.nfcCardStatus = nfcCardStatus; }

    public RegistrationSource getRegistrationSource() { return registrationSource; }
    public void setRegistrationSource(RegistrationSource registrationSource) { this.registrationSource = registrationSource; }

    public Boolean getIsVerified() { return isVerified; }
    public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }

    public Long getKioskCentreId() { return kioskCentreId; }
    public void setKioskCentreId(Long kioskCentreId) { this.kioskCentreId = kioskCentreId; }
}
