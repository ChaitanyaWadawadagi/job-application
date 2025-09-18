package com.syntacs.mapper;

import com.syntacs.dto.WorkerDTO;
import com.syntacs.model.Worker;
import com.syntacs.util.NfcCardStatus;
import org.springframework.stereotype.Component;

@Component
public class WorkerMapper {

    // Convert DTO → Entity
    public static Worker toEntity(WorkerDTO dto) {
        if (dto == null) return null;

        Worker worker = new Worker();
        worker.setWorkerId(dto.getWorkerId());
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

        // Defaults if new
        if (worker.getNfcCardStatus() == null) {
            worker.setNfcCardStatus(NfcCardStatus.PENDING);
        }
        if (worker.getIsVerified() == null) {
            worker.setIsVerified(false);
        }
        if (worker.getGigLevel() == null) {
            worker.setGigLevel(1.0);
        }

        return worker;
    }

    // Convert Entity → DTO
    public static WorkerDTO toDTO(Worker worker) {
        if (worker == null) return null;

        WorkerDTO dto = new WorkerDTO();
        dto.setWorkerId(worker.getWorkerId());
        dto.setWorkerName(worker.getWorkerName());
        dto.setBirthDate(worker.getBirthDate());
        dto.setWorkerPhone(worker.getWorkerPhone());
        dto.setWorkerEmail(worker.getWorkerEmail());
        dto.setLocation(worker.getLocation());
        dto.setWorkCategory(worker.getWorkCategory());
        dto.setPreferredTravelDistance(worker.getPreferredTravelDistance());
        dto.setMinWageRange(worker.getMinWageRange());
        dto.setMaxWageRange(worker.getMaxWageRange());
        dto.setRegistrationSource(worker.getRegistrationSource());
        dto.setKioskCentreId(worker.getKioskCentreId());
        dto.setNfcCardStatus(worker.getNfcCardStatus());
        dto.setIsVerified(worker.getIsVerified());
        dto.setGigLevel(worker.getGigLevel());

        return dto;
    }
}
