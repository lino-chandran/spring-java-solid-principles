package com.lino.api.service;

import com.lino.api.model.PaymentType;

public interface PaymentProcessorFactory {
    PaymentProcessor createProcessor(PaymentType paymentType);
    Validator createValidator(PaymentType validatorType);
}
