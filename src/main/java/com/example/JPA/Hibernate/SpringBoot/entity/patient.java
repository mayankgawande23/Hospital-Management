package com.example.JPA.Hibernate.SpringBoot.entity;

import com.example.JPA.Hibernate.SpringBoot.entity.type.BloodGroup;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@ToString
@Table(
        name = "Patient_tbl",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_email",columnNames = {"email"}),
                @UniqueConstraint(name="birth_date", columnNames = {"name,date"})
        },
        indexes = {
                @Index(name = "date",columnList = "date")
        }
)
@Getter
@Setter
@Builder
public class patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 40)
    private String name;

    @ToString.Exclude
    private LocalDate date;

    @Column(unique = true,nullable = false,updatable = true)
    private String email;

    private String gender;

    @MapsId
    @OneToOne
    private User user;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true)
    @JoinColumn(unique = true)
    private Insurance insurance;  // owner side

    @ToString.Exclude
    @OneToMany(mappedBy = "patient" ,cascade = CascadeType.ALL)
    private List<Appointment> appointments;















//    @Override
//    public String toString() {
//        return "patient{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", date=" + date +
//                ", email='" + email + '\'' +
//                ", gender='" + gender + '\'' +
//                '}';
//    }
}
