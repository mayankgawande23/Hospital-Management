package com.example.JPA.Hibernate.SpringBoot;

import com.example.JPA.Hibernate.SpringBoot.Respository.PatientRepository;
import com.example.JPA.Hibernate.SpringBoot.Service.patientService;
import com.example.JPA.Hibernate.SpringBoot.entity.type.BloodGroup;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class patientTest {
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private patientService patientService;

    @Test
    public void getpatient(){
       List<patient> patientList =  patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void getpatientbyid(){
       patient p1 =  patientService.getpatientbyId(1L);
        System.out.println(p1);
    }

    @Test
    public void findbyemail(){
        patient p = patientRepository.findByEmail("mayank@gmail.com");
        System.out.println(p);
    }
    @Test
    public void findbybirthdate(){
        patient p = patientRepository.findByDate(LocalDate.of(1999,11,05));
        System.out.println(p);
    }
    @Test
    public void findbirthatebetween(){
       List<patient> p = patientRepository.findByDateBetween(LocalDate.of(1995,1,1),LocalDate.of(2005,1,1));
//        System.out.println(p);
        for(patient patient : p){
            System.out.println(patient);
        }
    }

    @Test
    public void findbynamecontaining(){
        List<patient> p = patientRepository.findByNameContaining("a");
        System.out.println(p);
    }

    @Test
    public void findbynamecontainnigorderby(){
        List<patient> p = patientRepository.findByNameContainingOrderById("a");
//        System.out.println(p);
        for(patient patient : p){
            System.out.println(patient);
        }
    }

    @Test
    public void findbybloodgroup() {
        List<patient> p = patientRepository.findByBloodGroup(BloodGroup.B_POSITIVE);
//        System.out.println(p);
        for (patient patient : p) {
            System.out.println(patient);
        }
    }
    @Test
    public void findbybornafterdate() {
        List<patient> p = patientRepository. findByBornAfterDate( LocalDate.of(1999,12,1));
//        System.out.println(p);
        for (patient patient : p) {
            System.out.println(patient);
        }
    }

    @Test
    public void countbg() {
        List<Object[]> p = patientRepository.countBloodGroupType();
//        System.out.println(p);
        for (Object[] patient : p) {
            System.out.println(patient[0] +" "+ patient[1]);
        }
    }

}
