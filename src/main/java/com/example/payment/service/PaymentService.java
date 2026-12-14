package com.example.payment.service;
import com.example.payment.api.PaymentResponse;
import com.example.payment.storage.PaymentStorage;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service
public class PaymentService {
    private final PaymentStorage storage;
    public PaymentService(PaymentStorage storage) { this.storage = storage; }
    public PaymentResponse pay(Long id, BigDecimal amount) {
        String status = amount.compareTo(new BigDecimal("10000")) > 0 ? "DECLINED" : "PAID";
        return storage.save(new PaymentResponse(id, status));
    }
    public PaymentResponse find(Long id) {
        return storage.find(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));
    }
}
