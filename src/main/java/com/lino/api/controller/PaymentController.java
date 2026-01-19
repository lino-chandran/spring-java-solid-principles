package com.lino.api.controller;

import com.lino.api.model.PaymentRequest;
import com.lino.api.model.PaymentResponse;
import com.lino.api.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/school/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/fee/pay")
    public PaymentResponse pay(@Valid PaymentRequest req){
        return paymentService.processPayment(req);
    }
}
