package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}