package com.example.JPA.Hibernate.SpringBoot.entity;


import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true , length = 100)
    private String provider;

    @Column(nullable = false, length = 50)
    private LocalDate validUntil;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @ToString.Exclude
    @OneToOne(mappedBy = "insurance")
    private patient patient;    // inversion side
}
