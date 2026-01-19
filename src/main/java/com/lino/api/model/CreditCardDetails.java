package com.lino.api.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class CreditCardDetails {
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
    private String cvv;
    private String authorizationCode;
}
