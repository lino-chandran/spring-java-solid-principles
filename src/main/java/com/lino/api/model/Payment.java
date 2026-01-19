package com.lino.api.model;

import com.lino.api.service.PaymentProcessor;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payment_tbl")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long id;
    @Column(name = "amount")
    private double amount;
    @Column(name = "payment_date")
    private LocalDateTime paymentDate;
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    @Column(name = "payment_type")
    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;
    @Column(name = "fee_type")
    @Enumerated(EnumType.STRING)
    private FeeType feeType;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "cardNumber", column = @Column(name = "cc_no")),
            @AttributeOverride(name = "cardHolderName", column = @Column(name = "cc_holder_name")),
            @AttributeOverride(name = "expiryDate", column = @Column(name = "cc_exp_date")),
            @AttributeOverride(name = "authorizationCode", column = @Column(name = "cc_auth_code"))
    })
    private CreditCardDetails creditCardDetails;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "paypalEmail", column = @Column(name = "pp_payer_email")),
            @AttributeOverride(name = "paypalId", column = @Column(name = "pp_payer_id")),
            @AttributeOverride(name = "transactionId", column = @Column(name = "pp_txn_id"))
    })
    private PaypalDetails paypalDetails;

}
