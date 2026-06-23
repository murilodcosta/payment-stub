package com.murilodcosta.payment_stub.dto;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,
        String paymentMethod
) {
}
