package com.example.JPA.Hibernate.SpringBoot;

import com.example.JPA.Hibernate.SpringBoot.Service.AppointmentService;
import com.example.JPA.Hibernate.SpringBoot.entity.Appointment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void appointmentTest(){
        Appointment appointment = Appointment.builder().appointmentDate(LocalDateTime.now()).reason("Tooth problem").build();
      var newappointment =  appointmentService.createNewAppointment(appointment,1L,1L);

        System.out.println(appointment);

        var reassignappointment = appointmentService.reassignAppointmentToNewDoctor(newappointment.getId(), 2L);

        System.out.println(reassignappointment);
    }


}
