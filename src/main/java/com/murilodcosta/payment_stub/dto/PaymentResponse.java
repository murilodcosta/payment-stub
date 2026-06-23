package com.murilodcosta.payment_stub.dto;

public record PaymentResponse(
        String status,
        String transactionId
) {
}
