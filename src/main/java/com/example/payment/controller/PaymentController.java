package com.example.payment.controller;
import com.example.payment.api.*;
import com.example.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping({"/payments", "/api/v1/payments", "/api/v2/payments"})
public class PaymentController {
    private final PaymentService service;
    public PaymentController(PaymentService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse pay(@Valid @RequestBody PaymentRequest request) { return service.pay(request.orderId(), request.amount()); }
    @GetMapping("/{orderId}")
    public PaymentResponse find(@PathVariable Long orderId) { return service.find(orderId); }
}
