package com.lino.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "student_tbl")
public class Student {
    @Id
    @Column(name = "student_id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "student_name", nullable = false)
    private String firstName;
    @Column(name = "student_lastname", nullable = false)
    private String lastName;
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    @Column(name = "marks")
    private List<Mark> marks;
    @Column(name = "total_marks")
    private double totalMarks;
    @Column(name = "average_marks")
    private double averageMarks;
    @Transient
    private NotificationPreference notificationPreference;

}
