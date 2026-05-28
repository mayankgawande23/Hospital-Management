package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}