package com.saloon.manage.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.saloon.manage.Entity.Worker;
import com.saloon.manage.Entity.WorkerUnavailability;

public interface WorkerService {

    Worker addWorker(Worker worker);

    Optional<Worker> getWorkerByEmail(String email);

    List<Worker> getAllWorkers();

    List<Worker> getAvailableWorkers();

    List<Worker> getWorkersBySpecialization(String specialization);

    Worker updateWorker(Long id, Worker worker);

    void deleteWorker(Long id);

    Boolean existsByEmail(String email);

    Worker updateAvailability(Long id, Boolean isAvailable);

    // ADMIN: approve/decline a worker registration
    Worker approveWorker(Long id);

    Worker declineWorker(Long id);

    List<Worker> getPendingWorkers();

    // WORKER: mark unavailable days/slots
    WorkerUnavailability addUnavailability(Long workerId, LocalDate date, String slot, String reason);

    List<WorkerUnavailability> getUnavailability(Long workerId);

    void removeUnavailability(Long unavailabilityId);
}