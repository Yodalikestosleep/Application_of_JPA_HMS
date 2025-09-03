package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class  Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime birthDate;

    private String email;

    private String gender;


    @Enumerated(value = EnumType.STRING)
    private BloodGroupType bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;


    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.EAGER) //This will ensure that deleting a patient will delete the associated insurance record as well.
    @JoinColumn(unique = true)
    //@ToString.Exclude//Every one to one mapping have column unique //this change the name of field in insuarnce table
    private Insurance insurance;//this is the owning side


    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL,fetch = FetchType.EAGER) //bydefault orphan removal is false
    //This is the owning side of onetomany and will delete all the instances with patient id when patient is deleted
    // this become inverse side of the relationship
    //@ToString.Exclude //the exlude from tostring is not recommended for large collections
    //make sure to use fetch type laze for this , bydefault it is lazy for onetomany
    private Set<Appointment> appointmentSet = new HashSet<>();
}
