package com.saloon.manage.Controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saloon.manage.Entity.Worker;
import com.saloon.manage.Entity.WorkerUnavailability;
import com.saloon.manage.Service.Impl.WorkerServiceImpl;

@RestController
@RequestMapping("/api/workers")
public class WorkerController {

    @Autowired
    private WorkerServiceImpl workerService;

    // Add worker
    @PostMapping("/add")
    public ResponseEntity<Worker> addWorker(@RequestBody Worker worker) {
        Worker savedWorker = workerService.addWorker(worker);
        return ResponseEntity.ok(savedWorker);
    }

    // Get worker by email
    @GetMapping("/email/{email}")
    public ResponseEntity<Worker> getWorkerByEmail(@PathVariable String email) {
        Optional<Worker> worker = workerService.getWorkerByEmail(email);
        return worker.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all workers
    @GetMapping("/all")
    public ResponseEntity<List<Worker>> getAllWorkers() {
        List<Worker> workers = workerService.getAllWorkers();
        return ResponseEntity.ok(workers);
    }

    // Get available workers
    @GetMapping("/available")
    public ResponseEntity<List<Worker>> getAvailableWorkers() {
        List<Worker> workers = workerService.getAvailableWorkers();
        return ResponseEntity.ok(workers);
    }

    // Get workers by specialization
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Worker>> getWorkersBySpecialization(@PathVariable String specialization) {
        List<Worker> workers = workerService.getWorkersBySpecialization(specialization);
        return ResponseEntity.ok(workers);
    }

    // Update worker
    @PutMapping("/update/{id}")
    public ResponseEntity<Worker> updateWorker(@PathVariable Long id, @RequestBody Worker worker) {
        Worker updatedWorker = workerService.updateWorker(id, worker);
        return ResponseEntity.ok(updatedWorker);
    }

    // Update availability
    @PutMapping("/availability/{id}/{isAvailable}")
    public ResponseEntity<Worker> updateAvailability(@PathVariable Long id, @PathVariable Boolean isAvailable) {
        Worker worker = workerService.updateAvailability(id, isAvailable);
        return ResponseEntity.ok(worker);
    }

    // Delete worker
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteWorker(@PathVariable Long id) {
        workerService.deleteWorker(id);
        return ResponseEntity.ok("Worker deleted successfully");
    }

    // ADMIN: approve a worker registration
    @PutMapping("/approve/{id}")
    public ResponseEntity<Worker> approveWorker(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.approveWorker(id));
    }

    // ADMIN: decline a worker registration
    @PutMapping("/decline/{id}")
    public ResponseEntity<Worker> declineWorker(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.declineWorker(id));
    }

    // ADMIN: view workers pending approval
    @GetMapping("/pending")
    public ResponseEntity<List<Worker>> getPendingWorkers() {
        return ResponseEntity.ok(workerService.getPendingWorkers());
    }

    // WORKER: mark an unavailable day/slot. Body: { "date": "2026-08-01", "slot": "MORNING", "reason": "..." }
    @PostMapping("/{id}/unavailable")
    public ResponseEntity<WorkerUnavailability> addUnavailability(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        LocalDate date = LocalDate.parse(body.get("date"));
        String slot = body.get("slot");
        String reason = body.get("reason");
        return ResponseEntity.ok(workerService.addUnavailability(id, date, slot, reason));
    }

    // View a worker's unavailable days/slots
    @GetMapping("/{id}/unavailable")
    public ResponseEntity<List<WorkerUnavailability>> getUnavailability(@PathVariable Long id) {
        return ResponseEntity.ok(workerService.getUnavailability(id));
    }

    // WORKER: remove a previously marked unavailability entry
    @DeleteMapping("/unavailable/{unavailabilityId}")
    public ResponseEntity<String> removeUnavailability(@PathVariable Long unavailabilityId) {
        workerService.removeUnavailability(unavailabilityId);
        return ResponseEntity.ok("Unavailability entry removed");
    }
}