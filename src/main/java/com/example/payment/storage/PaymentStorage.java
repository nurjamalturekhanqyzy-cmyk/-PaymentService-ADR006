package com.example.payment.storage;
import com.example.payment.api.PaymentResponse;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;
@Repository
public class PaymentStorage {
    private final ConcurrentHashMap<Long, PaymentResponse> data = new ConcurrentHashMap<>();
    public PaymentResponse save(PaymentResponse response) { data.put(response.orderId(), response); return response; }
    public Optional<PaymentResponse> find(Long id) { return Optional.ofNullable(data.get(id)); }
}
