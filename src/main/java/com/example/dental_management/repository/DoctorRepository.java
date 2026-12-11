package com.example.dental_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dental_management.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

}
