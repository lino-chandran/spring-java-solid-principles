package com.lino.api.model;

import com.lino.api.service.PaymentProcessor;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class PaypalPaymentProcessor implements PaymentProcessor {
    private final PaypalDetails paypalDetails;
    @Override
    public PaymentResponse processPayment() {
        if(paypalDetails == null) {
            return new PaymentResponse(null, Boolean.FALSE, "Invalid paypal details");
        } else if (Objects.isNull(paypalDetails.getPaypalId())) {
            return new PaymentResponse(null, Boolean.FALSE, "Paypal id is mandatory");
        } else if (Objects.isNull(paypalDetails.getPaypalEmail())) {
            return new PaymentResponse(null, Boolean.FALSE, "Paypal email is mandatory");
        } else if (Objects.isNull(paypalDetails.getPaypalCurrency())) {
            return new PaymentResponse(null, Boolean.FALSE, "Paypal currency is mandatory");
        } else if (Objects.isNull(paypalDetails.getPaypalPassword())) {
            return new PaymentResponse(null, Boolean.FALSE, "Paypal password is mandatory");
        } else if (Objects.isNull(paypalDetails.getPaypalSignature())) {
            return new PaymentResponse(null, Boolean.FALSE, "Paypal signature is mandatory");
        }
        try{
            Thread.sleep(1000);
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.TRUE, null);
        }catch (InterruptedException e){
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.FALSE, "Error processing payment");
        }
    }
}
