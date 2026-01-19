package com.lino.api.utils;

import com.lino.api.model.*;

import java.time.LocalDateTime;

public class PaymentUtils {

    public static Payment getPaymentEntity(PaymentRequest request, PaymentResponse paymentResponse, Student student){
        Payment payment = new Payment();
        payment.setAmount(request.getAmount());
        payment.setPaymentType(request.getPaymentType());
        payment.setFeeType(request.getFeeType());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStudent(student);
        payment.setCreditCardDetails(request.getCreditCardDetails());
        payment.setPaypalDetails(request.getPaypalDetails());

        if(PaymentType.CREDIT.equals(request.getPaymentType())){
            payment.getCreditCardDetails().setAuthorizationCode(paymentResponse.getReferenceId());
        } else if (PaymentType.PAYPAL.equals(request.getPaymentType())) {
            payment.getPaypalDetails().setTransactionId(paymentResponse.getReferenceId());
        }
        return payment;
    }
}
