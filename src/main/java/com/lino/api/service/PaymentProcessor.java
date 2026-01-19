package com.lino.api.service;

import com.lino.api.model.PaymentResponse;
import com.lino.api.model.PaymentType;

public interface PaymentProcessor {
    PaymentResponse processPayment();
    PaymentType getSupportedType();
}
