package com.example.JPA.Hibernate.SpringBoot;

import com.example.JPA.Hibernate.SpringBoot.Service.InsuranceService;
import com.example.JPA.Hibernate.SpringBoot.entity.Insurance;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void setInsurance(){
        Insurance insurance = Insurance.builder().provider("HDFC").validUntil(LocalDate.of(2222,11,5)).createdAt(LocalDateTime.now()).build();
        patient patient = insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println(patient);

        patient newpatient = insuranceService.disassociateInsuranceFromPatient(1L);
        System.out.println(newpatient);
    }


}