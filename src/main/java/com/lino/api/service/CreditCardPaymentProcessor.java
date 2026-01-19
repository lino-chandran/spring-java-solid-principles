package com.lino.api.service;

import com.lino.api.model.CreditCardDetails;
import com.lino.api.model.PaymentResponse;
import com.lino.api.model.PaymentType;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class CreditCardPaymentProcessor implements PaymentProcessor{

    private final CreditCardDetails creditCardDetails;

    @Override
    public PaymentResponse processPayment() {
        try{
            Thread.sleep(1000);
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.TRUE, null);
        } catch (InterruptedException e) {
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.FALSE, null);
        }
    }

    @Override
    public PaymentType getSupportedType() {
        return PaymentType.CREDIT;
    }
}
