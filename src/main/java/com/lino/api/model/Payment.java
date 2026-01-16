package com.lino.api.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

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
    private PaymentType paymentType;
    @Column(name = "fee_type")
    private FeeType feeType;
}
