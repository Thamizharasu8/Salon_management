package com.saloon.manage.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "worker_unavailability")
public class WorkerUnavailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    @Column(nullable = false)
    private LocalDate unavailableDate;

    // Optional: e.g. "MORNING", "AFTERNOON", "FULL_DAY". Null/blank = whole day.
    @Column
    private String slot;

    @Column
    private String reason;

    // Getters
    public Long getId() { return id; }
    public Worker getWorker() { return worker; }
    public LocalDate getUnavailableDate() { return unavailableDate; }
    public String getSlot() { return slot; }
    public String getReason() { return reason; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setWorker(Worker worker) { this.worker = worker; }
    public void setUnavailableDate(LocalDate unavailableDate) { this.unavailableDate = unavailableDate; }
    public void setSlot(String slot) { this.slot = slot; }
    public void setReason(String reason) { this.reason = reason; }
}
