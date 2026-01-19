package com.lino.api.service;

import com.lino.api.model.PaymentType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DefaultPaymentProcessorFactory implements PaymentProcessorFactory {

    private final Map<PaymentType, PaymentProcessor> paymentProcessorMap;
    private final Map<PaymentType, Validator> validatorMap;

    DefaultPaymentProcessorFactory(List<PaymentProcessor> paymentProcessorList,  List<Validator> validatorList) {
        paymentProcessorMap = paymentProcessorList.stream()
                .collect(Collectors.toMap(PaymentProcessor::getSupportedType,
                        paymentProcessor -> paymentProcessor));
        validatorMap = validatorList.stream()
                .collect(Collectors.toMap(Validator::getValidatorType, validator -> validator));
    }
    @Override
    public PaymentProcessor createProcessor(PaymentType paymentType) {
        return paymentProcessorMap.get(paymentType);
    }

    @Override
    public Validator createValidator(PaymentType paymentType) {
        return validatorMap.get(paymentType);
    }
}
