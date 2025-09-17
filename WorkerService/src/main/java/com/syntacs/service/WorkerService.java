package com.syntacs.service;

import com.syntacs.dto.WorkerDTO;
import java.util.List;

public interface WorkerService {

    WorkerDTO registerWorker(WorkerDTO workerDTO);

    WorkerDTO getWorker(Long workerId);

    List<WorkerDTO> getAllWorkers();

    WorkerDTO updateWorker(Long workerId, WorkerDTO workerDTO);

    void deleteWorker(Long workerId);

    WorkerDTO verifyWorkerByAdmin(Long workerId);

    WorkerDTO issueNfcCard(Long workerId);

    WorkerDTO recalculateGigLevel(Long workerId);
}
