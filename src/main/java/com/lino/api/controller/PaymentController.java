package com.lino.api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/school/api/v1/payments")
public class PaymentController {

    @PostMapping("/fee/pay")
    public void pay(){

    }
}
