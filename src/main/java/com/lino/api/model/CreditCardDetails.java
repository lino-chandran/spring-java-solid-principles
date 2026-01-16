package com.lino.api.model;

import lombok.Data;

@Data
public class CreditCardDetails {
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
    private String cvv;
}
