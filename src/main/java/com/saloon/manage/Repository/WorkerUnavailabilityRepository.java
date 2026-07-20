package com.saloon.manage.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saloon.manage.Entity.WorkerUnavailability;

@Repository
public interface WorkerUnavailabilityRepository extends JpaRepository<WorkerUnavailability, Long> {

    List<WorkerUnavailability> findByWorkerId(Long workerId);
}
