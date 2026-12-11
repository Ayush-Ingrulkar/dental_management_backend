package com.example.dental_management.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dental_management.dto.PatientDTO;
import com.example.dental_management.dto.PatientRegistrationRequest;
import com.example.dental_management.entity.AppUser;
import com.example.dental_management.entity.Patient;
import com.example.dental_management.entity.Role;
import com.example.dental_management.exception.ConflictException;
import com.example.dental_management.exception.ResourceNotFoundException;
import com.example.dental_management.repository.PatientRepository;
import com.example.dental_management.repository.UserRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public PatientService(
            PatientRepository patientRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Patient registration with login account
    @Transactional
    public PatientDTO registerPatient(PatientRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email is already registered.");
        }

        Patient patient = new Patient();

        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());

        Patient savedPatient = patientRepository.save(patient);

        AppUser user = new AppUser();

        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.PATIENT);
        user.setPatient(savedPatient);

        userRepository.save(user);

        return PatientDTO.fromEntity(savedPatient);
    }

    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public PatientDTO savePatient(PatientDTO patientDTO) {

        Patient patient = new Patient();

        patient.setName(patientDTO.getName());
        patient.setEmail(patientDTO.getEmail());
        patient.setPhone(patientDTO.getPhone());

        Patient savedPatient = patientRepository.save(patient);

        return PatientDTO.fromEntity(savedPatient);
    }

    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(PatientDTO::fromEntity)
                .toList();
    }

    public PatientDTO getPatientById(Integer id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: " + id));

        return PatientDTO.fromEntity(patient);
    }

    public String deletePatient(Integer id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: " + id));

        patientRepository.delete(patient);

        return "Patient deleted successfully";
    }
}