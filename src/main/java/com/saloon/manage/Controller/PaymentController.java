package com.saloon.manage.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saloon.manage.Entity.Payment;
import com.saloon.manage.Service.Impl.PaymentServiceImpl;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentServiceImpl paymentService;

    // USER: pay for an appointment. Body: { "amount": 500.0, "paymentMethod": "UPI" }
    @PostMapping("/pay/{appointmentId}")
    public ResponseEntity<Payment> makePayment(@PathVariable Long appointmentId,
            @RequestBody Map<String, Object> body) {
        Double amount = Double.valueOf(body.get("amount").toString());
        String method = String.valueOf(body.get("paymentMethod"));
        return ResponseEntity.ok(paymentService.makePayment(appointmentId, amount, method));
    }

    // ADMIN: view all payments
    @GetMapping("/all")
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<List<Payment>> getPaymentsByAppointment(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(paymentService.getPaymentsByAppointment(appointmentId));
    }

    // ADMIN: revenue report (sum of all PAID payments)
    @GetMapping("/revenue")
    public ResponseEntity<Map<String, Double>> getRevenue() {
        return ResponseEntity.ok(Map.of("totalRevenue", paymentService.getTotalRevenue()));
    }
}
