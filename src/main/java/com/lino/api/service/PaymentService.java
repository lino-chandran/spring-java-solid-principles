package com.lino.api.service;

import com.lino.api.model.*;
import com.lino.api.repository.PaymentRepository;
import com.lino.api.repository.StudentRepository;
import com.lino.api.utils.PaymentUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final StudentRepository studentRepository;
    private final DefaultPaymentProcessorFactory paymentProcessorFactory;

    public PaymentResponse processPayment(PaymentRequest req){
        Validator validator = paymentProcessorFactory.createValidator(req.getPaymentType());
        validator.validate(req);
        Student student = studentRepository.findById(req.getStudentId())
            .orElseThrow(() -> new EntityNotFoundException("Student not found: " + req.getStudentId()));
        PaymentResponse paymentResponse = paymentProcessorFactory.createProcessor(req.getPaymentType()).processPayment();
        Payment payment = PaymentUtils.getPaymentEntity(req, paymentResponse, student);
        paymentRepository.save(payment);
        return paymentResponse;
    }
}
