package com.example.JPA.Hibernate.SpringBoot.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 50)
    private String name;

    @Column(nullable = false,length = 50)
    private String specialization;

    @Column(unique = true,nullable = false,length = 100)
    private String email;

    @MapsId()
    @OneToOne
    private User user;

}
