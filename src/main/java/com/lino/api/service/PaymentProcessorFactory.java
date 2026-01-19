package com.lino.api.service;

import com.lino.api.model.PaymentRequest;
import com.lino.api.model.PaymentType;
import com.lino.api.model.ValidatorType;

public interface PaymentProcessorFactory {
    PaymentProcessor createProcessor(PaymentType paymentType);
    Validator createValidator(PaymentType validatorType);
}
