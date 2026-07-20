package com.saloon.manage.Service;

import java.util.List;
import java.util.Optional;

import com.saloon.manage.Entity.Appointment;
import com.saloon.manage.Entity.AppointmentStatus;

public interface AppointmentService {

    Appointment bookAppointment(Appointment appointment);

    Optional<Appointment> getAppointmentById(Long id);

    List<Appointment> getAllAppointments();

    List<Appointment> getAppointmentsByUser(Long userId);

    List<Appointment> getAppointmentsByWorker(Long workerId);

    List<Appointment> getAppointmentsByStatus(AppointmentStatus status);

    List<Appointment> getAppointmentsByUserAndStatus(Long userId, AppointmentStatus status);

    List<Appointment> getAppointmentsByWorkerAndStatus(Long workerId, AppointmentStatus status);

    Appointment updateStatus(Long id, AppointmentStatus status);

    void cancelAppointment(Long id);

    Appointment rescheduleAppointment(Long id, java.time.LocalDateTime newDate);
}