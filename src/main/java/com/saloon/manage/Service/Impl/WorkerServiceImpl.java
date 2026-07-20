package com.saloon.manage.Service.Impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saloon.manage.Entity.Worker;
import com.saloon.manage.Entity.WorkerUnavailability;
import com.saloon.manage.Repository.WorkerRepository;
import com.saloon.manage.Repository.WorkerUnavailabilityRepository;
import com.saloon.manage.Service.WorkerService;

@Service
public class WorkerServiceImpl implements WorkerService {

    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private WorkerUnavailabilityRepository workerUnavailabilityRepository;

    @Override
    public Worker addWorker(Worker worker) {
        return workerRepository.save(worker);
    }

    @Override
    public Optional<Worker> getWorkerByEmail(String email) {
        return workerRepository.findByEmail(email);
    }

    @Override
    public List<Worker> getAllWorkers() {
        return workerRepository.findAll();
    }

    @Override
    public List<Worker> getAvailableWorkers() {
        // Only approved + active workers should be bookable
        return workerRepository.findByIsAvailable(true).stream()
                .filter(w -> Boolean.TRUE.equals(w.getIsApproved()) && Boolean.TRUE.equals(w.getIsActive()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Worker> getWorkersBySpecialization(String specialization) {
        return workerRepository.findBySpecialization(specialization);
    }

    @Override
    public Worker updateWorker(Long id, Worker worker) {
        worker.setId(id);
        return workerRepository.save(worker);
    }

    @Override
    public void deleteWorker(Long id) {
        workerRepository.deleteById(id);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return workerRepository.existsByEmail(email);
    }

    @Override
    public Worker updateAvailability(Long id, Boolean isAvailable) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        worker.setIsAvailable(isAvailable);
        return workerRepository.save(worker);
    }

    @Override
    public Worker approveWorker(Long id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        worker.setIsApproved(true);
        return workerRepository.save(worker);
    }

    @Override
    public Worker declineWorker(Long id) {
        Worker worker = workerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        worker.setIsApproved(false);
        worker.setIsActive(false);
        return workerRepository.save(worker);
    }

    @Override
    public List<Worker> getPendingWorkers() {
        return workerRepository.findAll().stream()
                .filter(w -> !Boolean.TRUE.equals(w.getIsApproved()))
                .collect(Collectors.toList());
    }

    @Override
    public WorkerUnavailability addUnavailability(Long workerId, LocalDate date, String slot, String reason) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));
        WorkerUnavailability unavailability = new WorkerUnavailability();
        unavailability.setWorker(worker);
        unavailability.setUnavailableDate(date);
        unavailability.setSlot(slot);
        unavailability.setReason(reason);
        return workerUnavailabilityRepository.save(unavailability);
    }

    @Override
    public List<WorkerUnavailability> getUnavailability(Long workerId) {
        return workerUnavailabilityRepository.findByWorkerId(workerId);
    }

    @Override
    public void removeUnavailability(Long unavailabilityId) {
        workerUnavailabilityRepository.deleteById(unavailabilityId);
    }
}