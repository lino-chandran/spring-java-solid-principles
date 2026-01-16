package com.lino.api.model;

import lombok.Data;

@Data
public class PaypalDetails {
    String paypalId;
    String paypalEmail;
    String paypalPassword;
    String paypalSignature;
    String paypalCurrency;
}
