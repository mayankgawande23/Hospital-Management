package com.example.JPA.Hibernate.SpringBoot.Respository;

import com.example.JPA.Hibernate.SpringBoot.entity.type.BloodGroup;
import com.example.JPA.Hibernate.SpringBoot.entity.patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<patient,Long> {

    patient findByEmail(String email);

    patient findByDate(LocalDate date);

   List<patient> findByDateBetween(LocalDate startdate, LocalDate enddate);

    List<patient> findByNameContaining(String a);

    List<patient> findByNameContainingOrderById(String a);



    // jarkarta persistance query langauge

//    List<patient> findByBloodGroup(BloodGroup bloodGroup);      // isse bhi ka skte h
    @Query("select p from patient p where p.bloodGroup = ?1")
    List<patient> findByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

    @Query("select p from patient p where date > :date")
    List<patient> findByBornAfterDate(@Param("date") LocalDate date);

    @Query("select p.bloodGroup, count(bloodGroup) from patient p group by p.bloodGroup  ")
    List<Object[]> countBloodGroupType();


}
