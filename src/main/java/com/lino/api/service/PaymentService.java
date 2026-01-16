package com.lino.api.service;

import com.lino.api.model.Payment;
import com.lino.api.model.PaymentResponse;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentResponse initiatePayment(Payment payment){
        return null;
    }

    private PaymentResponse processPayment(PaymentProcessor paymentProcessor){
        return paymentProcessor.processPayment();
    }
}
