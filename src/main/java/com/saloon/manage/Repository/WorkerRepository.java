package com.saloon.manage.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saloon.manage.Entity.Worker;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {

    // Find worker by email
    Optional<Worker> findByEmail(String email);

    // Check if email exists
    Boolean existsByEmail(String email);

    // Find all available workers
    List<Worker> findByIsAvailable(Boolean isAvailable);

    // Find workers by specialization
    List<Worker> findBySpecialization(String specialization);

    // Find all active workers
    List<Worker> findByIsActive(Boolean isActive);
}