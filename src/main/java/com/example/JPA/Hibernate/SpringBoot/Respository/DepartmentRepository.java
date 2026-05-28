package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}