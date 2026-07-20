package com.saloon.manage.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saloon.manage.Entity.Appointment;
import com.saloon.manage.Entity.AppointmentStatus;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Find appointments by user
    List<Appointment> findByUserId(Long userId);

    // Find appointments by worker
    List<Appointment> findByWorkerId(Long workerId);

    // Find appointments by status
    List<Appointment> findByStatus(AppointmentStatus status);

    // Find appointments by user and status
    List<Appointment> findByUserIdAndStatus(Long userId, AppointmentStatus status);

    // Find appointments by worker and status
    List<Appointment> findByWorkerIdAndStatus(Long workerId, AppointmentStatus status);
}