package com.lino.api.service;

import com.lino.api.model.CreditCardDetails;
import com.lino.api.model.PaymentResponse;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class CreditCardPaymentProcessor implements PaymentProcessor{

    private final CreditCardDetails creditCardDetails;

    @Override
    public PaymentResponse processPayment() {
        try{
            if(creditCardDetails == null) {
                return new PaymentResponse(null, Boolean.FALSE, "Invalid credit card details");
            } else if (Objects.isNull(creditCardDetails.getCardNumber())) {
                return new PaymentResponse(null, Boolean.FALSE, "Card number is mandatory");
            } else if (Objects.isNull(creditCardDetails.getCardHolderName())) {
                return new PaymentResponse(null, Boolean.FALSE, "Card holder name is mandatory");
            } else if (Objects.isNull(creditCardDetails.getExpiryDate())) {
                return new PaymentResponse(null, Boolean.FALSE, "Expiry date is mandatory");
            } else if (Objects.isNull(creditCardDetails.getCvv())) {
                return new PaymentResponse(null, Boolean.FALSE, "CVV is mandatory");
            }
            Thread.sleep(1000);
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.TRUE, null);
        } catch (InterruptedException e) {
            return new PaymentResponse(UUID.randomUUID().toString(), Boolean.FALSE, null);
        }
    }
}
