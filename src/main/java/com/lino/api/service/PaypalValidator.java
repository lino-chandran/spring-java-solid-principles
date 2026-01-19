package com.lino.api.service;

import com.lino.api.model.PaymentRequest;
import com.lino.api.model.PaymentType;
import com.lino.api.model.PaypalDetails;

public class PaypalValidator implements Validator{
    @Override
    public void validate(PaymentRequest paymentRequest) {
        PaypalDetails details = paymentRequest.getPaypalDetails();
        if (details == null) throw new IllegalArgumentException("PayPal details are missing");
        if (details.getPaypalId() == null) throw new IllegalArgumentException("PayPal ID is mandatory");
        if (details.getPaypalEmail() == null) throw new IllegalArgumentException("PayPal email is mandatory");
        if (details.getPaypalCurrency() == null) throw new IllegalArgumentException("PayPal currency is mandatory");
        if (details.getPaypalPassword() == null) throw new IllegalArgumentException("PayPal password is mandatory");
        if (details.getPaypalSignature() == null) throw new IllegalArgumentException("PayPal signature is mandatory");

    }

    @Override
    public PaymentType getValidatorType() {
        return PaymentType.PAYPAL;
    }
}
