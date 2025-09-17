package com.syntacs.jobatm.WorkerService.mapper;

import com.syntacs.jobatm.WorkerService.dto.WorkerRequestDTO;
import com.syntacs.jobatm.WorkerService.dto.WorkerResponseDTO;
import com.syntacs.model.Worker;

public class WorkerMapper {

    // Convert Request DTO to Entity
    public static Worker toEntity(WorkerRequestDTO dto) {
        if (dto == null) return null;

        Worker worker = new Worker();
        worker.setWorkerName(dto.getWorkerName());
        worker.setBirthDate(dto.getBirthDate());
        worker.setWorkerPhone(dto.getWorkerPhone());
        worker.setWorkerEmail(dto.getWorkerEmail());
        worker.setWorkerPasswordHash(dto.getWorkerPasswordHash());
        worker.setLocation(dto.getLocation());
        worker.setWorkCategory(dto.getWorkCategory());
        worker.setPreferredTravelDistance(dto.getPreferredTravelDistance());
        worker.setMinWageRange(dto.getMinWageRange());
        worker.setMaxWageRange(dto.getMaxWageRange());
        worker.setRegistrationSource(dto.getRegistrationSource());
        worker.setKioskCentreId(dto.getKioskCentreId());

        // Initial NFC card status is PENDING
        worker.setNfcCardStatus(com.yourcompany.yourapp.enums.NfcCardStatus.PENDING);

        // Initially not verified
        worker.setIsVerified(false);

        // Initial gig level
        worker.setGigLevel(1.0);

        return worker;
    }

    // Convert Entity to Response DTO
    public static WorkerResponseDTO toResponseDTO(Worker worker) {
        if (worker == null) return null;

        WorkerResponseDTO dto = new WorkerResponseDTO();
        dto.setWorkerId(worker.getWorkerId());
        dto.setWorkerName(worker.getWorkerName());
        dto.setBirthDate(worker.getBirthDate());
        dto.setWorkerPhone(worker.getWorkerPhone());
        dto.setWorkerEmail(worker.getWorkerEmail());
        dto.setLocation(worker.getLocation());
        dto.setWorkCategory(worker.getWorkCategory());
        dto.setGigLevel(worker.getGigLevel());
        dto.setNfcCardStatus(worker.getNfcCardStatus());
        dto.setRegistrationSource(worker.getRegistrationSource());
        dto.setIsVerified(worker.getIsVerified());
        dto.setKioskCentreId(worker.getKioskCentreId());

        return dto;
    }
}
