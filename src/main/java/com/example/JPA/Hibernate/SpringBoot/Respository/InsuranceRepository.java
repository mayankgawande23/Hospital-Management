package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}