package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String email;


    @Column(nullable = false,length=100)
    private String name;

    @Column(nullable = false,length=50)
    private String specialization;

    @OneToMany(mappedBy = "doctor")
    private Set<Appointment> appointmentSet = new HashSet<>();


}
