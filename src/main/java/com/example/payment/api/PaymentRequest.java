package com.example.payment.api;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record PaymentRequest(@NotNull @Positive Long orderId, @NotNull @DecimalMin("0.01") BigDecimal amount) {}
