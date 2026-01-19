package com.lino.api.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull
    private Long studentId;
    @NotNull
    private Double amount;
    @NotNull
    private PaymentType paymentType;
    @NotNull
    private FeeType feeType;

    private CreditCardDetails creditCardDetails;
    private PaypalDetails paypalDetails;
}
