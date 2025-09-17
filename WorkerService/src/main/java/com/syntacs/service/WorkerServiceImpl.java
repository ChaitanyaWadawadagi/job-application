package com.syntacs.service;

import com.syntacs.dto.WorkerDTO;
import com.syntacs.mapper.WorkerMapper;
import com.syntacs.model.Worker;
import com.syntacs.repository.WorkerRepository;
import com.syntacs.util.NfcCardStatus;
import com.syntacs.util.RegistrationSource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkerServiceImpl implements WorkerService {

    private final WorkerRepository workerRepository;
    private final WorkerMapper workerMapper;
    private final RestTemplate restTemplate;

    public WorkerServiceImpl(WorkerRepository workerRepository,
                             WorkerMapper workerMapper,
                             RestTemplate restTemplate) {
        this.workerRepository = workerRepository;
        this.workerMapper = workerMapper;
        this.restTemplate = restTemplate;
    }

    @Override
    public WorkerDTO registerWorker(WorkerDTO workerDTO) {
        Worker worker = workerMapper.toEntity(workerDTO);
        worker.setNfcCardStatus(NfcCardStatus.PENDING);
        worker.setRegistrationSource(workerDTO.getRegistrationSource());
        worker.setIsVerified(false);
        Worker saved = workerRepository.save(worker);
        return workerMapper.toDto(saved);
    }

    @Override
    public WorkerDTO getWorker(Long workerId) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        return workerMapper.toDto(worker);
    }

    @Override
    public List<WorkerDTO> getAllWorkers() {
        return workerRepository.findAll().stream()
                .map(workerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public WorkerDTO updateWorker(Long workerId, WorkerDTO workerDTO) {
        Worker existing = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        workerMapper.updateEntityFromDto(workerDTO, existing);
        Worker updated = workerRepository.save(existing);
        return workerMapper.toDto(updated);
    }

    @Override
    public void deleteWorker(Long workerId) {
        workerRepository.deleteById(workerId);
    }

    @Override
    public WorkerDTO verifyWorkerByAdmin(Long workerId) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        worker.setIsVerified(true);
        workerRepository.save(worker);

        // You could call other MS here using RestTemplate if needed
        // Example: notify employer or logging service
        return workerMapper.toDto(worker);
    }

    @Override
    public WorkerDTO issueNfcCard(Long workerId) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        if (!worker.getIsVerified()) {
            throw new RuntimeException("Worker not verified by admin yet");
        }

        // Simple NFC generation simulation
        String nfcId = "NFC-" + worker.getWorkerId() + "-" + System.currentTimeMillis();
        worker.setNfcCardId(nfcId);
        worker.setNfcCardStatus(NfcCardStatus.ACTIVE);
        Worker updated = workerRepository.save(worker);
        return workerMapper.toDto(updated);
    }

    @Override
    public WorkerDTO recalculateGigLevel(Long workerId) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        // Gig level formula: completed jobs / total accepted jobs, simplified
        double totalJobs = worker.getAssignedJobs().size();
        double completedJobs = worker.getAssignedJobs().stream()
                .filter(j -> j.getCompletionStatus().name().equals("COMPLETED"))
                .count();

        double gigLevel = totalJobs == 0 ? 1.0 : (completedJobs / totalJobs) * 5; // scale 1-5
        worker.setGigLevel(Math.min(Math.max(gigLevel, 1.0), 5.0));
        Worker updated = workerRepository.save(worker);
        return workerMapper.toDto(updated);
    }
}


// package com.jobatm.worker.service;

// import com.jobatm.worker.dto.WorkerDTO;
// import com.jobatm.worker.entity.Worker;
// import com.jobatm.worker.mapper.WorkerMapper;
// import com.jobatm.worker.repository.WorkerRepository;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.util.List;
// import java.util.stream.Collectors;

// @Service
// @Transactional
// public class WorkerServiceImpl implements WorkerService {

//     private final WorkerRepository workerRepository;
//     private final WorkerMapper workerMapper;

//     public WorkerServiceImpl(WorkerRepository workerRepository, WorkerMapper workerMapper) {
//         this.workerRepository = workerRepository;
//         this.workerMapper = workerMapper;
//     }

//     @Override
//     public WorkerDTO createWorker(WorkerDTO workerDTO) {
//         Worker worker = workerMapper.toEntity(workerDTO);
//         Worker savedWorker = workerRepository.save(worker);
//         return workerMapper.toDto(savedWorker);
//     }

//     @Override
//     public WorkerDTO getWorkerById(Long workerId) {
//         Worker worker = workerRepository.findById(workerId)
//                 .orElseThrow(() -> new RuntimeException("Worker not found with id: " + workerId));
//         return workerMapper.toDto(worker);
//     }

//     @Override
//     public List<WorkerDTO> getAllWorkers() {
//         return workerRepository.findAll()
//                 .stream()
//                 .map(workerMapper::toDto)
//                 .collect(Collectors.toList());
//     }

//     @Override
//     public WorkerDTO updateWorker(Long workerId, WorkerDTO workerDTO) {
//         Worker existingWorker = workerRepository.findById(workerId)
//                 .orElseThrow(() -> new RuntimeException("Worker not found with id: " + workerId));

//         // Map updated fields
//         workerMapper.updateEntityFromDto(workerDTO, existingWorker);

//         Worker updatedWorker = workerRepository.save(existingWorker);
//         return workerMapper.toDto(updatedWorker);
//     }

//     @Override
//     public void deleteWorker(Long workerId) {
//         workerRepository.deleteById(workerId);
//     }

//     // ✅ Recalculate gig level based on jobs accepted/completed
//     @Override
//     public WorkerDTO recalculateGigLevel(Long workerId) {
//         Worker worker = workerRepository.findById(workerId)
//                 .orElseThrow(() -> new RuntimeException("Worker not found with id: " + workerId));

//         double totalJobs = worker.getAssignedJobs().size();
//         double completedJobs = worker.getAssignedJobs().stream()
//                 .filter(job -> "COMPLETED".equals(job.getCompletionStatus().name()))
//                 .count();

//         double acceptanceRate = totalJobs > 0 ? worker.getJobAcceptanceRate() : 0.0;
//         double completionRate = totalJobs > 0 ? completedJobs / totalJobs : 0.0;

//         // Simple formula to calculate gig level
//         double newGigLevel = (acceptanceRate + completionRate) / 2;
//         worker.setGigLevel(Math.round(newGigLevel * 100.0) / 100.0);

//         workerRepository.save(worker);
//         return workerMapper.toDto(worker);
//     }

//     // ✅ Filtering methods
//     @Override
//     public List<WorkerDTO> getWorkersBySkill(String skill) {
//         return workerRepository.findAll().stream()
//                 .filter(worker -> worker.getSkills().stream()
//                         .anyMatch(s -> s.getSkill().equalsIgnoreCase(skill)))
//                 .map(workerMapper::toDto)
//                 .collect(Collectors.toList());
//     }

//     @Override
//     public List<WorkerDTO> getWorkersByLocation(String location) {
//         return workerRepository.findAll().stream()
//                 .filter(worker -> worker.getLocation().equalsIgnoreCase(location))
//                 .map(workerMapper::toDto)
//                 .collect(Collectors.toList());
//     }

//     @Override
//     public List<WorkerDTO> getWorkersByGigLevel(Double min, Double max) {
//         return workerRepository.findAll().stream()
//                 .filter(worker -> worker.getGigLevel() >= min && worker.getGigLevel() <= max)
//                 .map(workerMapper::toDto)
//                 .collect(Collectors.toList());
//     }

//     @Override
//     public List<WorkerDTO> getWorkersByRegistrationSource(String source) {
//         return workerRepository.findAll().stream()
//                 .filter(worker -> worker.getRegistrationSource().name().equalsIgnoreCase(source))
//                 .map(workerMapper::toDto)
//                 .collect(Collectors.toList());
//     }
// }
