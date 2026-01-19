package com.lino.api.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class PaypalDetails {
    String paypalId;
    String paypalEmail;
    String paypalPassword;
    String paypalSignature;
    String paypalCurrency;
    String transactionId;
}
