package com.lino.api.service;

import com.lino.api.model.CreditCardDetails;
import com.lino.api.model.PaymentRequest;
import com.lino.api.model.PaymentType;
import org.springframework.stereotype.Component;

@Component
public class CreditCardValidator implements Validator{
    @Override
    public void validate(PaymentRequest paymentRequest) {

        CreditCardDetails details = paymentRequest.getCreditCardDetails();
        if (details == null) throw new IllegalArgumentException("Credit card details are missing");
        if (details.getCardNumber() == null) throw new IllegalArgumentException("Card number is mandatory");
        if (details.getCardHolderName() == null) throw new IllegalArgumentException("Card holder name is mandatory");
        if (details.getExpiryDate() == null) throw new IllegalArgumentException("Expiry date is mandatory");
        if (details.getCvv() == null) throw new IllegalArgumentException("CVV is mandatory");

    }

    @Override
    public PaymentType getValidatorType() {
        return PaymentType.CREDIT;
    }
}
