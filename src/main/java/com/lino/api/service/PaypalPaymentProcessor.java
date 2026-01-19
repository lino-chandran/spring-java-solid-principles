package com.lino.api.service;

import com.lino.api.model.PaymentResponse;
import com.lino.api.model.PaymentType;
import com.lino.api.model.PaypalDetails;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class PaypalPaymentProcessor implements PaymentProcessor {
    private final PaypalDetails paypalDetails;
    @Override
    public PaymentResponse processPayment() {
        try{
            Thread.sleep(1000);
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.TRUE, null);
        }catch (InterruptedException e){
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.FALSE, "Error processing payment");
        }
    }

    @Override
    public PaymentType getSupportedType() {
        return PaymentType.PAYPAL;
    }
}
