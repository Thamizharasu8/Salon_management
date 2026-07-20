package com.saloon.manage.Controller;

import java.time.LocalDateTime;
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

import com.saloon.manage.Entity.Appointment;
import com.saloon.manage.Entity.AppointmentStatus;
import com.saloon.manage.Service.Impl.AppointmentServiceImpl;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentServiceImpl appointmentService;

    // USER: Book appointment (also carries the chosen/preferred worker on the Appointment body)
    @PostMapping("/book")
    public ResponseEntity<Appointment> bookAppointment(@RequestBody Appointment appointment) {
        Appointment saved = appointmentService.bookAppointment(appointment);
        return ResponseEntity.ok(saved);
    }

    // Get single appointment
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Optional<Appointment> appointment = appointmentService.getAppointmentById(id);
        return appointment.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ADMIN: View all appointments
    @GetMapping("/all")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    // USER: View own appointments
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByUser(userId));
    }

    // WORKER: View assigned appointments
    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByWorker(@PathVariable Long workerId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByWorker(workerId));
    }

    // Filter by status (e.g. pending, accepted, in_progress, completed, cancelled)
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByStatus(status));
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByUserAndStatus(
            @PathVariable Long userId, @PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByUserAndStatus(userId, status));
    }

    @GetMapping("/worker/{workerId}/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByWorkerAndStatus(
            @PathVariable Long workerId, @PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByWorkerAndStatus(workerId, status));
    }

    // ADMIN / WORKER: generic status update (accept, start progress, complete, etc.)
    @PutMapping("/status/{id}/{status}")
    public ResponseEntity<Appointment> updateStatus(@PathVariable Long id, @PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.updateStatus(id, status));
    }

    // WORKER: accept an assigned appointment
    @PutMapping("/worker/accept/{id}")
    public ResponseEntity<Appointment> acceptAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.updateStatus(id, AppointmentStatus.ACCEPTED));
    }

    // WORKER: reject an assigned appointment (falls back to cancelled)
    @PutMapping("/worker/reject/{id}")
    public ResponseEntity<Appointment> rejectAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(appointmentService.getAppointmentById(id).orElseThrow());
    }

    // ADMIN / USER: cancel appointment
    @PutMapping("/cancel/{id}")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }

    // USER: reschedule appointment. Body: { "newDate": "2026-08-01T10:00:00" }
    @PutMapping("/reschedule/{id}")
    public ResponseEntity<Appointment> rescheduleAppointment(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        LocalDateTime newDate = LocalDateTime.parse(body.get("newDate"));
        return ResponseEntity.ok(appointmentService.rescheduleAppointment(id, newDate));
    }

    // ADMIN: delete an appointment record entirely
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok("Appointment cancelled (soft delete)");
    }
}
