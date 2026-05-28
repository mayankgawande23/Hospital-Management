package com.example.JPA.Hibernate.SpringBoot.Service;

import com.example.JPA.Hibernate.SpringBoot.Respository.AppointmentRepository;
import com.example.JPA.Hibernate.SpringBoot.Respository.DoctorRepository;
import com.example.JPA.Hibernate.SpringBoot.Respository.PatientRepository;
import com.example.JPA.Hibernate.SpringBoot.entity.Appointment;
import com.example.JPA.Hibernate.SpringBoot.entity.Doctor;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.print.Doc;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorID , Long patientId){
            patient p = patientRepository.findById(patientId).orElseThrow(() -> new IllegalArgumentException("patient not found"));
            Doctor doctor = doctorRepository.findById(doctorID).orElseThrow(() -> new IllegalArgumentException("doctor not found"));

         if(appointment.getId() != null) throw new IllegalArgumentException("this is not new appointment");

         appointment.setDoctor(doctor);
         appointment.setPatient(p);

         p.getAppointments().add(appointment);          // bidirectional consistency

         return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reassignAppointmentToNewDoctor(Long appointmentId, Long doctorId){

        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new IllegalArgumentException("app not founf"));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);    // this will automatically save appointment because it is dirty

        return appointment;

    }
}
