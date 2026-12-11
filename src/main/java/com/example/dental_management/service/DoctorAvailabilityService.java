package com.example.dental_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dental_management.entity.Doctor;
import com.example.dental_management.entity.DoctorAvailability;
import com.example.dental_management.repository.DoctorAvailabilityRepository;
import com.example.dental_management.repository.DoctorRepository;

@Service
public class DoctorAvailabilityService {

    private final DoctorAvailabilityRepository availabilityRepository;
    private final DoctorRepository doctorRepository;

    public DoctorAvailabilityService(
            DoctorAvailabilityRepository availabilityRepository,
            DoctorRepository doctorRepository) {

        this.availabilityRepository = availabilityRepository;
        this.doctorRepository = doctorRepository;
    }

    // Assign availability to a doctor
    public DoctorAvailability saveAvailability(
            Integer doctorId, DoctorAvailability availability) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        availability.setDoctor(doctor);

        return availabilityRepository.save(availability);
    }

    // Get all availability records
    public List<DoctorAvailability> getAllAvailability() {
        return availabilityRepository.findAll();
    }

    // Get availability by doctor ID
    public List<DoctorAvailability> getAvailabilityByDoctor(Integer doctorId) {
        return availabilityRepository.findAvailabilityByDoctorId(doctorId);
    }

    // Delete availability
    public void deleteAvailability(Integer availabilityId) {
        availabilityRepository.deleteById(availabilityId);
    }
}