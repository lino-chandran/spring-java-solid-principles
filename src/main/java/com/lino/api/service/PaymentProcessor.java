package com.lino.api.service;

import com.lino.api.model.PaymentResponse;

public interface PaymentProcessor {
    PaymentResponse processPayment();
}
