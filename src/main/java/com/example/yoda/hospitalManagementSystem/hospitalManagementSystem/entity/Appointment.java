package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity;

import com.sun.source.doctree.EscapeTree;
import jakarta.persistence.*;
import jakarta.servlet.annotation.HttpConstraint;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length=500)
    private String reason;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    @ToString.Exclude
    private Patient patient;


    @ManyToOne(fetch = FetchType.LAZY) //Many to One have fetch type EAGER by default
    @ToString.Exclude
    @JoinColumn(nullable = false)
    private Doctor doctor;

}
