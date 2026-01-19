package com.lino.api.service;

import com.lino.api.model.PaymentRequest;
import com.lino.api.model.PaymentType;

public interface Validator {

    void validate(PaymentRequest paymentRequest);
    PaymentType getValidatorType();
}
