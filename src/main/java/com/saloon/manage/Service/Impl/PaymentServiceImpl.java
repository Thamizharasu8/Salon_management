package com.saloon.manage.Service.Impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saloon.manage.Entity.Appointment;
import com.saloon.manage.Entity.Payment;
import com.saloon.manage.Entity.PaymentStatus;
import com.saloon.manage.Repository.AppointmentRepository;
import com.saloon.manage.Repository.PaymentRepository;
import com.saloon.manage.Service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public Payment makePayment(Long appointmentId, Double amount, String paymentMethod) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        Payment payment = new Payment();
        payment.setAppointment(appointment);
        payment.setAmount(amount);
        payment.setPaymentMethod(paymentMethod);
        payment.setStatus(PaymentStatus.PAID);
        payment.setPaidAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public List<Payment> getPaymentsByAppointment(Long appointmentId) {
        return paymentRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public Double getTotalRevenue() {
        return paymentRepository.getTotalRevenue();
    }
}
