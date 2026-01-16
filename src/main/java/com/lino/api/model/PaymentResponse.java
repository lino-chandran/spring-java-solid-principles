package com.lino.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResponse {
    private String referenceId;
    private boolean success;
    private String message;
}
