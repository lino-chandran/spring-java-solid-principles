package com.lino.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "marks_tbl")
public class Mark {
    @Id
    @Column(name = "marks_id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
    @Column(name = "subject", nullable = false)
    private String subject;
    @Column(name = "marks", nullable = false)
    private double marks;
}
