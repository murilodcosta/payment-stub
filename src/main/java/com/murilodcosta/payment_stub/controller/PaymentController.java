package com.murilodcosta.payment_stub.controller;

import com.murilodcosta.payment_stub.dto.PaymentRequest;
import com.murilodcosta.payment_stub.dto.PaymentResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @RequestMapping("/process")
    public PaymentResponse processPayment(@RequestBody PaymentRequest paymentRequest){
        // Simulate payment processing logic
        String status = "SUCCESS"; // or "failure" based on some logic
        String transactionId = UUID.randomUUID().toString(); // Generate a unique transaction ID

        return new PaymentResponse(status, transactionId);
    }
}
