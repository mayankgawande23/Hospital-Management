package com.example.JPA.Hibernate.SpringBoot.Service;

import com.example.JPA.Hibernate.SpringBoot.Respository.PatientRepository;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class patientService {
    private PatientRepository patientRepository;

@Transactional
    public patient getpatientbyId(Long id){
       patient p1 = patientRepository.findById(id).orElseThrow();
        patient p2 = patientRepository.findById(id).orElseThrow();

        p1 = p2;
//        System.out.println(p);
        return p2;
    }

}
