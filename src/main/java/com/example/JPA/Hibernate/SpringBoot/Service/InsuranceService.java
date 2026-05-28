package com.example.JPA.Hibernate.SpringBoot.Service;

import com.example.JPA.Hibernate.SpringBoot.Respository.InsuranceRepository;
import com.example.JPA.Hibernate.SpringBoot.Respository.PatientRepository;
import com.example.JPA.Hibernate.SpringBoot.entity.Insurance;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        patient patient = patientRepository.findById(patientId).orElseThrow(()-> new IllegalArgumentException("Patient not found"));
       patient.setInsurance(insurance);


////        patientRepository.save(patient);
        insurance.setPatient(patient);         // bidirectional consistency
        return patient;

    }

    @Transactional
    public patient disassociateInsuranceFromPatient(Long PateintId){
        patient patient = patientRepository.findById(PateintId).orElseThrow();
       patient.setInsurance(null);       // set insurance to null

        return patient;
    }
}
