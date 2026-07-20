package com.saloon.manage.Service;

import java.util.List;

import com.saloon.manage.Entity.Payment;

public interface PaymentService {

    Payment makePayment(Long appointmentId, Double amount, String paymentMethod);

    List<Payment> getAllPayments();

    List<Payment> getPaymentsByAppointment(Long appointmentId);

    Double getTotalRevenue();
}
