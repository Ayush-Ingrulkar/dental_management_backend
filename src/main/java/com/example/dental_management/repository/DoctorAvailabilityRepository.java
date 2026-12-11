package com.example.dental_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.dental_management.entity.DoctorAvailability;

public interface DoctorAvailabilityRepository extends JpaRepository<DoctorAvailability, Integer> {

    @Query("SELECT da FROM DoctorAvailability da WHERE da.doctor.doctor_Id = :doctorId")
    List<DoctorAvailability> findAvailabilityByDoctorId(@Param("doctorId") Integer doctorId);

}